package app;

import java.util.Scanner;

/** Small interactive entry point for the greeting application. */
public final class GreetingApp {
    private GreetingApp() { }

    public static void main(String[] args) {
        String name;
        if (args.length > 0) {
            name = String.join(" ", args);
        } else {
            System.out.print("Votre prénom : ");
            try (Scanner input = new Scanner(System.in)) {
                name = input.hasNextLine() ? input.nextLine() : "";
            }
        }
        System.out.println(GreetingService.greet(name));
    }
}
