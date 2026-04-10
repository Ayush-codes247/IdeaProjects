package Class.ExceptionHanling;

public class E4 {
    public static void main(String[] args) {
        int[] n = new int[10];
        try{
            fillArray(n);
        } catch (ArithmeticException e) {
            System.out.println("Mathematical error");
        }
    }
    public static void fillArray(int[] arr) throws ArithmeticException {
        for (int i = 0; i < arr.length; i++) {
            arr[i] /= i;
        }
    }
}
