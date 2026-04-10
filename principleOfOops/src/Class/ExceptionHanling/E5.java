package Class.ExceptionHanling;

public class E5 {
    public static void main(String[] args) throws MoneyUnderflowException {
        banking(500, 50);
    }
    public static void banking(int withdraw, int balance) throws MoneyUnderflowException {
        if(withdraw > balance){
            throw new MoneyUnderflowException("Insufficient Balance");
        }
        System.out.println("Withdraw: " + withdraw);
    }
}
