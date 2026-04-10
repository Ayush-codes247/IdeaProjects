package properties.inheritance;

public class Main {
    public static void main(String[] args) {
    Box box1 = new Box(4.5 , 67 , 45.6);
    Box box2 = new Box(box1);

    BoxWeight box3 = new BoxWeight(2 ,4, 6, 15);

    //reference of parent and object of child.
    Box box4 = new BoxWeight(2, 4, 6, 8);

    //Reference of child and object of parent.
    // Gives Error.
//        The access of variable is given to variables inside BoxWeight
//        This includes l,w,h and weight.
//        But you are making the object of Box.
//        Box(Parent class) doesn't know about weight variable, how will it call the constructor(Child class) to initialise weight(Child class).
//          BoxWeight box5 = new Box(2, 3, 4);
        System.out.println(box4.l + " " + box4.w + " " + box4.h + " ");
    }
}
