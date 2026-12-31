import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("demo", ".txt");
        try {
            // Write, append and read text in one call each
            Files.writeString(file, "first line\n");                        // UTF-8 by default
            Files.writeString(file, "second line \u20B9\n", StandardOpenOption.APPEND);

            String content = Files.readString(file);
            System.out.println(content.lines().count() + " lines, " + content.length() + " chars, "
                    + Files.size(file) + " bytes");

            Files.write(file, new byte[]{(byte) 0xC3, 0x28});              // invalid UTF-8
            try {
                Files.readString(file);
            } catch (MalformedInputException e) {
                System.out.println("bad encoding detected");
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
