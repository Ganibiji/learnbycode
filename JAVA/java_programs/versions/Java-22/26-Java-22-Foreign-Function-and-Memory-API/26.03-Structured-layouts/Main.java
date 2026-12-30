import java.lang.foreign.*;
import java.lang.invoke.VarHandle;
import static java.lang.foreign.MemoryLayout.PathElement.groupElement;

public class Main {
    // Describes a C struct with two int fields
    static final StructLayout POINT = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withName("x"),
            ValueLayout.JAVA_INT.withName("y"));
    static final VarHandle X = POINT.varHandle(groupElement("x"));
    static final VarHandle Y = POINT.varHandle(groupElement("y"));

    public static void main(String[] args) {
        try (Arena arena = Arena.ofConfined()) {
            SequenceLayout points = MemoryLayout.sequenceLayout(3, POINT);
            MemorySegment memory = arena.allocate(points);

            // Write x and y into each of the three structs
            for (int i = 0; i < 3; i++) {
                MemorySegment p = memory.asSlice(i * POINT.byteSize(), POINT);
                X.set(p, 0L, i);
                Y.set(p, 0L, i * i);
            }
            MemorySegment third = memory.asSlice(2 * POINT.byteSize(), POINT);
            System.out.println("size=" + memory.byteSize() + " x=" + X.get(third, 0L) + " y=" + Y.get(third, 0L));
        }
    }
}
