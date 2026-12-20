package app;

import java.io.File;
import java.sql.Statement;

/**
 * Deliberately unsafe examples for the SonarQube SAST exercise.
 * Do not use these patterns in production code.
 */
public final class VulnerablePatterns {
    private static final String DEMO_PASSWORD = "admin123";

    private VulnerablePatterns() { }

    /** Builds SQL by concatenating untrusted input (SQL injection example). */
    public static String unsafeUserQuery(String username) {
        return "SELECT * FROM users WHERE username = '" + username + "'";
    }

    /** Inserts unescaped input into HTML (reflected XSS example). */
    public static String unsafeHtml(String displayName) {
        return "<p>Hello " + displayName + "</p>";
    }

    /** Resolves an untrusted path without checking that it stays in the base directory. */
    public static File unsafeFilePath(File baseDirectory, String suppliedPath) {
        return new File(baseDirectory, suppliedPath);
    }

    /** Example sink kept unused so the source remains harmless when run. */
    public static void unsafeDatabaseCall(Statement statement, String username) throws Exception {
        statement.executeQuery(unsafeUserQuery(username));
    }

    public static String demoCredential() {
        return DEMO_PASSWORD;
    }
}
