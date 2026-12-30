import java.util.List;

public class Main {
    record Box<T>(T value) {}
    static <T> T first(List<T> list) { return list.get(0); }
    static double sum(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) total += n.doubleValue();
        return total;
    }

    public static void main(String[] args) {
        // The compiler checks the type for you
        Box<String> box = new Box<>("tea");
        System.out.println(box.value().length());
        System.out.println(first(List.of(7, 8)));
        System.out.println(sum(List.of(1, 2.5)));
    }
}
