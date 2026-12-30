import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("nio");
        Path file = dir.resolve("notes.txt");              // join path parts

        Files.write(file, Arrays.asList("one", "two"), StandardCharsets.UTF_8);
        Path copy = Files.copy(file, dir.resolve("copy.txt"));

        System.out.println(Files.readAllLines(copy, StandardCharsets.UTF_8));
        System.out.println(file.getFileName() + " size>0: " + (Files.size(file) > 0));

        // The exception type says exactly what went wrong
        try {
            Files.delete(dir.resolve("missing.txt"));
        } catch (NoSuchFileException e) {
            System.out.println("no such file");
        }
        Files.delete(copy);
        Files.delete(file);
        Files.delete(dir);
    }
}
