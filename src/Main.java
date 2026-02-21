import java.sql.SQLOutput;

public class Main {
    static void main() {

        // primitive
        int number = 5;
        char b = 'b';
        long longNumber = 5000000;
        double preciseFloatingPoint = 3.212352341233456;

        // non primitive
        String name = "Albert";

        // method call exemple
        System.out.println(name.toUpperCase());
        addExclamationPoint("hot dogs");

        //import from other files
        animal a = new animal();
        String dog = a.dog();
        System.out.println(dog);

    }

    // Method example:
    public static void addExclamationPoint(String s){
        System.out.println(s + "!");
    }
}
