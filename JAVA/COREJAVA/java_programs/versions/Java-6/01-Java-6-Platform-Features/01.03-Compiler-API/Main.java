import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;

public class Main {
    public static void main(String[] args) throws Exception {
        // Write a small source file into a temporary folder
        File dir = Files.createTempDirectory("gen").toFile();
        File source = new File(dir, "Greeting.java");
        Files.write(source.toPath(),
                "public class Greeting { public static String text() { return \"compiled at run time\"; } }".getBytes("UTF-8"));

        // 0 means the compilation succeeded
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        int result = compiler.run(null, null, null, source.getPath());
        System.out.println("exit code " + result);

        // Load the new class and call its method
        URLClassLoader loader = new URLClassLoader(new URL[] {dir.toURI().toURL()});
        Object text = loader.loadClass("Greeting").getMethod("text").invoke(null);
        System.out.println(text);
        loader.close();
    }
}
