import module java.base;

public class Main {
    public static void main(String[] args) {
        // These names come from several packages
        List<String> names = new ArrayList<>(List.of("b", "a"));        // java.util
        Collections.sort(names);
        Path path = Path.of("data", "file.txt");                        // java.nio.file
        LocalDate date = LocalDate.of(2026, 1, 1);                      // java.time
        var joined = names.stream().collect(Collectors.joining("+"));   // java.util.stream

        System.out.println(joined + " " + path.getFileName() + " " + date);
    }
}
