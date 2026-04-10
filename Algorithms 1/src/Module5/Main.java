package Module5;

public class Main {
    public static void main(String[] args) {
        Date date = new Date(1, 24, 2006);
        Date date2 = new Date(1, 24, 2006);

        if(date.compareTo(date2) == 0){
            System.out.println("Same date");
        }
        else{
            System.out.println("Different dates");
        }
    }
}
