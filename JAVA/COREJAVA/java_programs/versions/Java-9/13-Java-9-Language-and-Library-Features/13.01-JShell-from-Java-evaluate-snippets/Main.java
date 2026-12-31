import jdk.jshell.JShell;
import jdk.jshell.SnippetEvent;

public class Main {
    public static void main(String[] args) {
        // "local" runs snippets inside this JVM instead of starting a second one
        try (JShell shell = JShell.builder().executionEngine("local").build()) {
            String[] snippets = {
                "int a = 6 * 7",
                "int square(int n) { return n * n; }",   // top-level method, no class needed
                "square(a)",
                "String s = \"java\".repeat(2)",
                "int broken = \"text\""                   // rejected, the session continues
            };
            for (String code : snippets) {
                // Each snippet reports whether it was accepted
                for (SnippetEvent event : shell.eval(code)) {
                    System.out.println(code + "  =>  " + event.status()
                            + (event.value() == null ? "" : " " + event.value()));
                }
            }
        }
    }
}
