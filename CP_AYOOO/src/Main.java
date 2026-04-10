import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String s1 = scan.nextLine();
        String s2 = scan.nextLine();

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        int check = compare(s1,s2);
        if(check > 0){
            System.out.println("1");
        } else if (check < 0) {
            System.out.println("-1");
        }
        else {
            System.out.println("0");
        }
    }

    public static int compare(String s1, String s2){
        return s1.compareTo(s2);
    }
}
