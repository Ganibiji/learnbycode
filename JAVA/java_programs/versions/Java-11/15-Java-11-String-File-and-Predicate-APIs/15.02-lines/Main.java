import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        String csv = "id,name\r\n1,Asha\n2,Ben\n";     // mixed line endings

        // lines() handles every line ending style
        System.out.println(csv.lines().count());
        csv.lines().skip(1)
                .map(line -> line.split(",")[1])
                .forEach(System.out::println);

        // Indent every line
        System.out.println(csv.lines().map(l -> "| " + l).collect(Collectors.joining("\n")));
    }
}
