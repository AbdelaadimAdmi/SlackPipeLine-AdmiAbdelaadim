package app;

/** Formats greetings for the command line application. */
public final class GreetingService {
    private GreetingService() { }

    public static String greet(String name) {
        String recipient = name == null ? "" : name.strip();
        return recipient.isEmpty() ? "Bonjour !" : "Bonjour " + recipient + " !";
    }
}
