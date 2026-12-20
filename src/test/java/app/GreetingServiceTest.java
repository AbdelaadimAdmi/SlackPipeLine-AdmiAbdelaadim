package app;

/** Dependency-free checks used by the Jenkins pipeline. */
public final class GreetingServiceTest {
    private GreetingServiceTest() { }

    public static void main(String[] args) {
        verifies("Bonjour !", GreetingService.greet(null), "null");
        verifies("Bonjour !", GreetingService.greet("  \t "), "blank input");
        verifies("Bonjour Salah !", GreetingService.greet(" Salah "), "trimmed name");
        verifies("Bonjour Jean Paul !", GreetingService.greet("Jean Paul"), "multiword name");
        System.out.println("4 vérifications réussies.");
    }

    private static void verifies(String expected, String actual, String scenario) {
        if (!expected.equals(actual)) {
            throw new AssertionError(scenario + " : attendu « " + expected + " », obtenu « " + actual + " »");
        }
    }
}
