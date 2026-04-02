public class HelloApp{
    public static void main(String[] args) {

        String name;

        // Default case
        if (args.length == 0) {
            name = "World";
        } else {
            StringBuilder nameBuilder = new StringBuilder();

            // Append all names with comma
            for (String arg : args) {
                nameBuilder.append(arg).append(", ");
            }

            // Remove trailing ", "
            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + name + "!");
    }
}
