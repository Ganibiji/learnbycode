import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class Main {
    public static void main(String[] args) {
        // Look for any JavaScript engine on the class path
        ScriptEngine engine = new ScriptEngineManager().getEngineByName("javascript");
        if (engine == null) {
            System.out.println("no JavaScript engine in this JDK");
        } else {
            System.out.println("engine: " + engine.getFactory().getEngineName());
        }
    }
}
