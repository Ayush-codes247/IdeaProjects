import java.util.Scanner;

public class ag4  {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();
        for(int i = 0; i < t; i++){
            int n = scan.nextInt();
            int[] arr = new int[n];
            for(int j = 0; j < n; j++){
                arr[j] = scan.nextInt();
            }
            int count = 0;
            for(int k = 0; k < n-1 ; k++){
                if(arr[k] == arr[k+1]){
                    count++;
                }
            }

            System.out.println(n - 1 - count);
        }
    }
}


