package Class.MultiThreading;

public class Producer extends Thread {
    Buffer buffer;
    Producer(Buffer buffer) {
        this.buffer = buffer;
    }
    public void run(){
        for(int i = 0; i < 3; i++){
            buffer.produce(i);
        }
    }
}
