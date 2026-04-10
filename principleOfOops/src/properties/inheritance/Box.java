package properties.inheritance;

public class Box {
    protected double l;
    double w;
    double h;

    Box() {
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    //cube
    Box(double side){
        this.l = side;
        this.w = side;
        this.h = side;
    }

    public Box(double l, double w, double h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }

    Box(Box old){
        this.h = old.h;
        this.w = old.w;
        this.l = old.w;
    }

    public void info(){
        System.out.println("running the box");
    }
}
