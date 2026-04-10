package enumerations;
public class Basic {
    enum Week {
        Monday , Tuesday , Wednesday , Thursday , Friday, Saturday, Sunday;
        //These are constant variables
        //They are automatically set to public, static and final.
        //They cannot have child enums
        //Type is week.


        Week() {
            System.out.println("Constructor for " + this);
        }
    }

    public static void main(String[] args) {
        Week week;
        week = Week.Tuesday;
//        System.out.println(week);

//        for(Week day : Week.values()){
//            System.out.println(day);
//        }


    }
}
