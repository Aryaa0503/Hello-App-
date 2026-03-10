/**
 * HelloApp.java
 * UC2: Display Hello with Command Line Argument
 */

public class HelloApp {
    public static void main(String[] args) {

        // Check if user provided a name
        if (args.length > 0) {

            String name = args[0];
            System.out.println("Hello, " + name + "!");

        } else {


            System.out.println("Hello, World!");
        }

    }

}