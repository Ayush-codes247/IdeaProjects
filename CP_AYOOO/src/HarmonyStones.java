import java.util.Scanner;

public class HarmonyStones {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = scan.nextInt();
        }

        int maxLength = 0;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int max = Math.max(arr[i], arr[j]);
                int min = Math.min(arr[i], arr[j]);
                if (max - min == 1) {
                    int count = 0;
                    for (int k = 0; k < N; k++) {
                        if (arr[k] == max || arr[k] == min) {
                            count++;
                        }
                    }
                    maxLength = Math.max(maxLength, count);
                }
            }
        }
        System.out.println(maxLength);
    }
}
