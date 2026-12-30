import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {
    // Read a config file the Java 8 way
    static List<String> java8(Path p) throws IOException {
        String text = new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
        return Arrays.stream(text.split("\\r?\\n"))
                .map(String::trim)
                .filter(s -> !s.isEmpty() && !s.startsWith("#"))
                .collect(Collectors.toList());
    }

    // The same task with the Java 11 methods
    static List<String> java11(Path p) throws IOException {
        return Files.readString(p).lines()
                .map(String::strip)
                .filter(Predicate.not(String::isBlank))
                .filter(s -> !s.startsWith("#"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) throws IOException {
        Path p = Files.createTempFile("app", ".conf");
        Files.writeString(p, "# settings\n\n  port=8080 \nmode=prod\n");
        System.out.println(java8(p));
        System.out.println(java11(p));
        System.out.println(java8(p).equals(java11(p)));
        Files.delete(p);
    }
}
