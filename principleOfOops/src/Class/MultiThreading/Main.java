package Class.MultiThreading;

public class Main {
    public static void main(String[] args) {
//        Buffer buffer = new Buffer();
//        Producer producer = new Producer(buffer);
//        Consumer consumer = new Consumer(buffer);
//        producer.start();
//        consumer.start();

//        Bank bank = new Bank();
//        Father father  = new Father(bank);
//        Son son =  new Son(bank);
//        father.start();
//        son.start();
        EvenAndOdd e =  new EvenAndOdd(100);
        Thread evenThread  = new Thread(e::printEven);
        Thread oddThread = new Thread(e::printOdd);
        evenThread.start();
        oddThread.start();
    }
}
