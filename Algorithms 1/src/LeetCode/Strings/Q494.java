package LeetCode.Strings;

public class Q494 {
    public static String licenseKeyFormatting(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c != '-') sb.append(c);
        }
        String noDashes = sb.toString().toUpperCase();
        System.out.println(noDashes);
        int l = noDashes.length();
        int groups = l / k;
        int rem = l % k;
        StringBuilder sb2 = new StringBuilder();
        if (rem == 0) {
            for (int j = 0; j < groups; j++) {
                for (int p = j * k, r = 0; r < k; p++, r++) {
                    sb2.append(noDashes.charAt(p));
                }
                if(j != groups - 1) {
                    sb2.append("-");
                }
            }
        } else {
            for (int i = 0; i < rem; i++) {
                sb2.append(noDashes.charAt(i));
            }
            int pointer = rem;
            for (int j = 1; j <= groups; j++) {
                sb2.append("-");
                for (int p = pointer, r = 0; r < k; p++,  r++) {
                    sb2.append(noDashes.charAt(p));
                }
                pointer = pointer + k;
            }
        }

        return sb2.toString();
    }

    public static void main(String[] args) {
        String s = "2-5g-3-J"; int k = 2;
        String res = licenseKeyFormatting(s, k);
        System.out.println(res);
    }
}
