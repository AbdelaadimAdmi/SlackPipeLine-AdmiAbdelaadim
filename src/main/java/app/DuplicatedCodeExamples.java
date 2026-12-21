package app;

/** Deliberately repeated code for the SonarQube duplication exercise. */
public final class DuplicatedCodeExamples {
    private DuplicatedCodeExamples() { }

    public static int calculateFirstExample(int value) {
        int result = value;
        result += 2;
        result *= 3;
        result -= 4;
        result += 5;
        result *= 2;
        result -= 3;
        result += 7;
        result *= 2;
        result -= 6;
        result += 8;
        result *= 3;
        result -= 9;
        result += 10;
        result *= 2;
        return result;
    }

    public static int calculateSecondExample(int value) {
        int result = value;
        result += 2;
        result *= 3;
        result -= 4;
        result += 5;
        result *= 2;
        result -= 3;
        result += 7;
        result *= 2;
        result -= 6;
        result += 8;
        result *= 3;
        result -= 9;
        result += 10;
        result *= 2;
        return result;
    }
}
