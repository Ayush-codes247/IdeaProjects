import java.util.Scanner;

public class CrystalBalance {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] energy = new int[n];
            for (int i = 0; i < n; i++) {
                energy[i] = scanner.nextInt();
            }

            int spells = 0;
            for (int i = 0; i < n - 1; i++) {
                if (energy[i] == 1 && energy[i + 1] == 0) {
                    spells++;
                }
            }

            System.out.println(spells);
        }
    }
}
