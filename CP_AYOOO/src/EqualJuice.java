import java.util.Scanner;

public class EqualJuice {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        char c = sc.next().charAt(0);
        switch(c){
            case 'A':
        }
        int t = sc.nextInt();
        while (t-- > 0) {
            int numOfGlass = sc.nextInt();
            long[] juice = new long[numOfGlass];
            long totalJuice = 0;
            for (int i = 0; i < numOfGlass; i++) {
                juice[i] = sc.nextInt();
                totalJuice += juice[i];
            }
            int result = minOperation(numOfGlass, juice, totalJuice);
            System.out.println(result);

        }
    }
    static int minOperation(int n, long[] juice, long total){
        for(int k = n; k >= 1; k++){
            if(total % k == 0){
                long part = total / k;
                if(splittable(juice, k, part)){
                    return n - k;
                }
            }
        }
        return n -1;
    }

    private static boolean splittable(long[] juices, int k, long part) {
        int count = 0;
        long sum = 0;
        for(long juice : juices){
            sum += juice;
            if(sum == part){
                count++;
                sum = 0;
            } else if (sum > part) {
                return false;
            }
        }
        return count == k;
    }
}
