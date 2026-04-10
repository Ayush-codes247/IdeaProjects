package Class.MultiThreading;

public class Father extends Thread {
    Bank bank;
    public Father(Bank bank) {
        this.bank = bank;
    }
    public void run() {
        for(int i = 0; i < 5; i++){
            bank.deposit(15000 + i * 1000);
        }
    }
}
