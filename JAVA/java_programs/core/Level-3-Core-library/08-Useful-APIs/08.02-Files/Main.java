import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        // Create a temporary file to work with
        Path file = Files.createTempFile("notes", ".txt");
        Files.write(file, List.of("first", "second"));
        Files.writeString(file, "third\n", StandardOpenOption.APPEND);
        System.out.println(Files.readAllLines(file));
        // Read line by line
        try (var reader = Files.newBufferedReader(file)) {
            System.out.println("First line: " + reader.readLine());
        }
        Files.delete(file);
        System.out.println(Files.exists(file));
    }
}
