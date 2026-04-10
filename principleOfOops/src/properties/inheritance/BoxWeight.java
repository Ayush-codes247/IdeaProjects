package properties.inheritance;

public class BoxWeight extends Box{
    double weight;

    public BoxWeight(){
        this.weight = -1;
    }

    public BoxWeight(double l, double w, double h, double weight) {
        super(l, w, h);//This is calling the parent class constructor.
        //Used to initialise values in parent class constructor.
        this.weight = weight;
    }

    public static void main(String[] args) {
        Box obj = new Box(12 , 13, 14);
    }
}
