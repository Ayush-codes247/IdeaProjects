package Class.MultiThreading;

public class Buffer {
    int val;
    boolean produced = false;
     synchronized public void produce(int value) {
        while(produced) {
            try {
                wait();
            } catch (Exception e) {
                //INTERRUPTED-EXCEPTION POSSIBLE
                System.out.println(e.getMessage());
            }
        }
        this.val = value;
        produced = true;
        System.out.println(Thread.currentThread().getName() + " produced " + this.val);
        notify();
    }

    synchronized public void consume() {
        while(!produced){
            try{
                wait();
            }catch (Exception e) {
                //INTERRUPTED-EXCEPTION POSSIBLE
                System.out.println(e.getMessage());
            }
        }
        produced = false;
        System.out.println(Thread.currentThread().getName() + " consumed " + this.val);
        notify();
    }

}
