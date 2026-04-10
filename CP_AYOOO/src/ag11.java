import java.util.Scanner;

public class ag11 {
    static final int MOD = 1000000007;
    static long[] factorial;
    static long[] inverseFactorial;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        precomputeFactorials(1000000); // Precompute factorials up to 1,000,000

        int T = scanner.nextInt();
        StringBuilder result = new StringBuilder();

        while (T-- > 0) {
            int N = scanner.nextInt();
            int H = scanner.nextInt();
            int P = scanner.nextInt();

            if (H*P - N < 0) {
                result.append(0).append("\n");
            } else {
                // Calculate C(N-1, H-1) % MOD
                long ways = binomialCoefficient(N - 1, H - 1);
                result.append(ways).append("\n");
            }
        }

        System.out.print(result);
        scanner.close();
    }

    private static void precomputeFactorials(int max) {
        factorial = new long[max + 1];
        inverseFactorial = new long[max + 1];
        factorial[0] = 1;

        for (int i = 1; i <= max; i++) {
            factorial[i] = (factorial[i - 1] * i) % MOD;
        }

        // Compute inverse factorials
        inverseFactorial[max] = modInverse(factorial[max], MOD);
        for (int i = max - 1; i >= 0; i--) {
            inverseFactorial[i] = (inverseFactorial[i + 1] * (i + 1)) % MOD;
        }
    }

    private static long binomialCoefficient(int n, int k) {
        if (k > n || k < 0) {
            return 0;
        }
        return (factorial[n] * inverseFactorial[k] % MOD) * inverseFactorial[n - k] % MOD;
    }

    private static long modInverse(long a, long m) {
        return power(a, m - 2, m);
    }

    private static long power(long base, long exp, long mod) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }
}
