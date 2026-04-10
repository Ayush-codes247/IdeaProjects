package Class.MultiThreading;

public class EvenAndOdd{
    int a = 1;
    boolean isEven = false;
    int max;
    public EvenAndOdd(int max) {
        this.max = max;
    }
    synchronized void printEven(){
        while(a <= max) {
            while ((!isEven || a % 2 != 0) && a <= max) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if(a <= max) {
                System.out.println("Even : " + a);
                a++;
                isEven = false;
                notifyAll();
            }
        }
        notifyAll();
    }
    synchronized void printOdd() {
        while (a <= max) {
            while ((isEven || a % 2 != 1) && a <= max) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (a % 2 == 1) {
                System.out.println("Odd : " + a);
                a++;
                isEven = true;
                notifyAll();
            }
            notifyAll();
        }
    }
}
