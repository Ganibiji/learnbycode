public class Main {
    public static void main(String[] args) {
        // A text block keeps line breaks and needs no escaped quotes
        String template = """
                {
                  "user": "%s",
                  "active": %b,
                  "roles": ["admin", "dev"]
                }
                """;
        String json = template.formatted("asha", true);   // formatted() arrived with text blocks
        System.out.print(json);
        System.out.println(json.lines().count() + " lines");
    }
}
