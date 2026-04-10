package Class.MultiThreading;

public class Son extends Thread {
    Bank bank;
    public Son(Bank bank) {
        this.bank = bank;
    }
    public void run(){
        for(int i = 0; i < 5; i++){
            bank.withdraw();
        }
    }
}
