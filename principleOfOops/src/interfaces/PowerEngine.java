package interfaces;

public class PowerEngine implements Engine{

    public void acc(float topSpeedTime) {
        System.out.println("Power engine accelerates");
    }

    public void start() {
        System.out.println("power Engine starts");
    }

    public void stop() {
        System.out.println("Power Engine stops");
    }
}
