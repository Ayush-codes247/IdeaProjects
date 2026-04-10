package Class.MultiThreading;

public class Consumer extends Thread {
    Buffer buffer;
    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }
    public void run() {
        for(int i = 0; i < 3; i++){
            buffer.consume();
        }
    }
}
