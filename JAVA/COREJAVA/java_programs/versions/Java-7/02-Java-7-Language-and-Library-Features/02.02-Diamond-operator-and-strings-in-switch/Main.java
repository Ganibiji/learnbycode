import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // The right side takes its type from the left side
        Map<String, List<Integer>> marks = new HashMap<>();
        marks.put("asha", new ArrayList<>());
        marks.get("asha").add(91);
        System.out.println(marks);

        // Matching uses equals(), so it is case sensitive
        String command = "start";
        switch (command) {
            case "start":
                System.out.println("running");
                break;
            case "stop":
                System.out.println("stopped");
                break;
            default:
                System.out.println("unknown");
        }
    }
}
