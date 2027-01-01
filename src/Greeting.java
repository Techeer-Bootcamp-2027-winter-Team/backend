public class Greeting {
    public static void main(String[] args) {
        String name = args.length == 0 ? "Techeer" : args[0];
        System.out.println("Hello, " + name + "!");
    }
}
