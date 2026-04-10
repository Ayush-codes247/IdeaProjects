package MultiThreading;

public class Consumer extends Thread {
    Buffer buffer;
    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }
    public void run() {
        for (int i = 0; i < 25; i++) {
            this.buffer.consume();
        }
    }
}
