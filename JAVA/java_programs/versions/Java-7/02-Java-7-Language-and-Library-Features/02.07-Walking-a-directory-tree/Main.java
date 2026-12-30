import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Path root = Files.createTempDirectory("tree");
        Files.createDirectories(root.resolve("src/main"));
        Files.createFile(root.resolve("src/main/App.java"));
        Files.createFile(root.resolve("readme.txt"));

        final List<String> found = new ArrayList<>();
        // visitFile is called once for each file
        Files.walkFileTree(root, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                found.add(file.getFileName().toString());
                return FileVisitResult.CONTINUE;
            }
        });
        // The visit order is not defined, so sort before printing
        Collections.sort(found);
        System.out.println(found);
    }
}
