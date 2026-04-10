package interfaces;

public class Main {
    public static void main(String[] args) {
//        Car car = new Car();
//        car.acc(0.8f);
//        car.brake(0.9f);
//        car.start();
//        car.stop();

        NiceCar car = new NiceCar();

        car.start();
        car.startMusic();
        car.upgradeEngine();
        car.start();
        car.stopMusic();
        car.stop();

    }
}
