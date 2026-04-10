package access;

import properties.inheritance.Box;

public class BoxSubClass extends Box {

    public BoxSubClass(double l, double w, double h) {
        super(l, w, h);
    }

//    Box obj = new Box(1, 2, 3);
//    double l = obj.l;

//    Box obj = new BoxSubClass(1, 2 , 3);
//    obj.num;

//    protected l can only be accessed by the SUBCLASS, that extends its parent class.


}

