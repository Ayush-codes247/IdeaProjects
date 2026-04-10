package interfaces;

public class Car implements Engine , Brake , Media{

    @Override
    public void acc(float topSpeedTime) {
        System.out.println("The time taken to achieve top speed is : " + topSpeedTime);
    }

    @Override
    public void start() {
        System.out.println("I start like a normal car");
    }

    @Override
    public void stop() {
        System.out.println("I stop like a normal car");
    }

    @Override
    public void brake(float deaccTime) {
        System.out.println("Time taken to deacc is " + deaccTime);
    }


}
