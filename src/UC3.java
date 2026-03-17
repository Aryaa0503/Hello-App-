public class UC3 {
    public static void main(String[] args) {

        // Default value
        String name = "World";

        // Check if argument is passed
        if (args.length > 0) {
            name = args[0];
        }

        // Output greeting
        System.out.println("Hello, " + name + "!");
    }
}

