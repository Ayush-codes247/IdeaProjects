package Class.ExceptionHanling;

public class MoneyUnderflowException extends Exception {
    public MoneyUnderflowException(String message) {
        super(message);
    }
}
