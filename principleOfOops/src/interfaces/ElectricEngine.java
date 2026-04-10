package interfaces;

public class ElectricEngine implements Engine {

    public void acc(float topSpeedTime) {
        System.out.println("Electric engine accelerates");
    }

    public void start() {
        System.out.println("Electric Engine starts");
    }

    public void stop() {
        System.out.println("Electric Engine stops");
    }
}
