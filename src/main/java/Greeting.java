public class Greeting {
    public static String message(String name) {
        if (name == null || name.isBlank()) return "Bonjour !";
        return "Bonjour " + name.trim() + " !";
    }

    public static void main(String[] args) {
        System.out.println(message(args.length > 0 ? args[0] : null));
    }
}
