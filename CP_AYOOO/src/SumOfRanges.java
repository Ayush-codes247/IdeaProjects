import java.util.Scanner;

public class SumOfRanges {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int[] arr = new int[n];
        int[] prefixSum = new int[n + 1]; // Prefix sum array

        // Read array and compute prefix sum
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
            prefixSum[i + 1] = prefixSum[i] + arr[i];
        }

        // Process each query
        for (int i = 0; i < m; i++) {
            int l = scan.nextInt(); // Left index (zero-based)
            int r = scan.nextInt(); // Right index (zero-based)
            // Calculate range sum using prefix sum
            int rangeSum = prefixSum[r + 1] - prefixSum[l];
            System.out.println(rangeSum);
        }

        scan.close();
    }
}
