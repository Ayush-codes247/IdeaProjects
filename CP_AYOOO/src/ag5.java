import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ag5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder result = new StringBuilder();

        int T = Integer.parseInt(br.readLine()); // Number of test cases

        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine()); // Number of gems
            String S = br.readLine(); // Binary string S representing distribution

            if (isFairDistribution(S)) {
                result.append("YES\n");
            } else {
                result.append("NO\n");
            }
        }

        System.out.print(result.toString());
    }

    private static boolean isFairDistribution(String S) {
        int countAlice = 0; // Count of gems given to Alice (S[i] == '1')
        int countBob = 0;   // Count of gems given to Bob (S[i] == '0')
        int max = 0;

        for (char ch : S.toCharArray()) {
            if (ch == '1') {
                countAlice++;

            } else {
                countBob++;
            }
            max = Math.max(Integer.parseInt(String.valueOf(ch)), max);
        }

        // Check the fairness condition

        return Math.abs(countAlice - countBob) < max;
    }
}
