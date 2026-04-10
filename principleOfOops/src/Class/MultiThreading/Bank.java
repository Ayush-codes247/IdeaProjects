package Class.MultiThreading;

public class Bank extends Thread {
    int depositedMoney;
    boolean deposited = false;
    synchronized void deposit(int money) {
        while(deposited){
            try{
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        depositedMoney = money;
        System.out.println("Money deposited: " + depositedMoney);
        deposited = true;
        notify();
    }
    synchronized void withdraw() {
        // I can add conditions where only certain withdrawals are possible.
        while(!deposited){
            try{
                wait();
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        deposited = false;
        System.out.println("Money withdrawn: " + depositedMoney);
        notify();
    }
}
