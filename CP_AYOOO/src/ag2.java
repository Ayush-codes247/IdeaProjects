import java.util.Scanner;

public class ag2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i<n ;i++ ){
            arr[i] = scan.nextInt();
        }
        int even = 0;
        int odd = 0;
        for(int i = 0; i < n; i++){
            if((i+1)%2 == 0){
                even += arr[i];
            }
            else{
                odd += arr[i];
            }
        }

        if(even == odd){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
