package MultiThreading;

public class Buffer {
    int val;
    boolean produced;

    synchronized public void produce(int value){
        while(this.produced){
            try{
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.val = value;
        this.produced = true;
        System.out.println("Produced: " + this.val);
        this.notify();
    }
    synchronized public void consume(){
        while(!this.produced){
            try{
                wait();
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.produced = false;
        System.out.println("Consumed: " + this.val);
        this.notify();
    }
}
