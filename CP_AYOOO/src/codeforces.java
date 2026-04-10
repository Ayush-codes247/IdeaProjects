import java.util.Scanner;

public class codeforces {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t,n;
            t=sc.nextInt();
            while(t-->0) {
                n = sc.nextInt();
                System.out.println(countUniqueTriangles(n));
            }
        }

    static long countUniqueTriangles(int n) {
        long tc = combination(n * n, 3);

        long rcc = 2 * n * combination(n, 3);

        long dc = 0;
        for (int k = 3; k <= n; k++) {
            dc += 2 * combination(k, 3);
        }
        long sdc = 0;
        for (int k = 3; k <= n - 1; k++) {
            sdc+= 2 * (n - k) * combination(k, 3);
        }
        return tc - (rcc + dc + sdc );

    }

        static long combination(int n, int r) {
            if (n < r) return 0;
            long res = 1;
            for (int i = 0; i < r; i++) {
                res *= (n - i);
                res /= (i + 1);
            }
            return res;
        }
}
