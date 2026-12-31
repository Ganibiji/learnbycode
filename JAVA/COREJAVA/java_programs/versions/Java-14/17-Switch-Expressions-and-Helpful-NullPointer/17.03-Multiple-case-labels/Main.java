public class Main {
    static String classify(char c) {
        return switch (Character.toLowerCase(c)) {
            // Several labels can share one case
            case 'a', 'e', 'i', 'o', 'u' -> "vowel";
            case ' ', '\t' -> "space";
            case '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' -> "digit";
            default -> "other";
        };
    }

    public static void main(String[] args) {
        for (char c : "A 7z".toCharArray()) {
            System.out.println("'" + c + "' " + classify(c));
        }
        // Arrow form in a statement: no fall-through either
        switch ("stop") {
            case "go", "start" -> System.out.println("running");
            case "stop", "halt" -> System.out.println("stopped");
            default -> System.out.println("?");
        }
    }
}
