public class GreetingTest {
    public static void main(String[] args) {
        check("Bonjour !", Greeting.message(null));
        check("Bonjour !", Greeting.message("  "));
        check("Bonjour Salah !", Greeting.message(" Salah "));
        System.out.println("3 tests réussis.");
    }

    private static void check(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Attendu : " + expected + " ; obtenu : " + actual);
        }
    }
}
