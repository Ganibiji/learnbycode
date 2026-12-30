import java.lang.foreign.*;

public class Main {
    public static void main(String[] args) {
        MemorySegment leaked;
        try (Arena arena = Arena.ofConfined()) {                    // owned by this thread
            // Allocate five ints outside the Java heap
            MemorySegment numbers = arena.allocate(ValueLayout.JAVA_INT, 5);
            for (int i = 0; i < 5; i++) {
                numbers.setAtIndex(ValueLayout.JAVA_INT, i, i * 10);
            }
            System.out.println(numbers.byteSize() + " bytes, third = "
                    + numbers.getAtIndex(ValueLayout.JAVA_INT, 2));
            System.out.println(numbers.elements(ValueLayout.JAVA_INT)
                    .mapToInt(s -> s.get(ValueLayout.JAVA_INT, 0)).sum());
            try {
                numbers.getAtIndex(ValueLayout.JAVA_INT, 5);        // bounds checked
            } catch (IndexOutOfBoundsException e) {
                System.out.println("out of bounds caught");
            }
            leaked = numbers;
        }                                                           // memory freed here
        try {
            // The memory is gone once the arena is closed
            leaked.get(ValueLayout.JAVA_INT, 0);
        } catch (IllegalStateException e) {
            System.out.println("use after free caught");
        }
    }
}
