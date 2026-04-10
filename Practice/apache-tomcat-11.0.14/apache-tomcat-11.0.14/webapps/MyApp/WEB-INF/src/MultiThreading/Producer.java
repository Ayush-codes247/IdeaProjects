package MultiThreading;

public class Producer extends Thread {
    Buffer buffer;
    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        for (int i = 0; i < 25; i++) {
            buffer.produce(i);
        }
    }
}
