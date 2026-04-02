public class HelloApp {
    public static void main(String[] args) {

        String name;

        // Default case
        if (args.length == 0) {
            name = "World";
        } else {
            // Using String.join
            name = String.join(", ", args);
        }

        System.out.println("Hello, " + name + "!");
    }
}
