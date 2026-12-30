import java.lang.foreign.*;
import java.lang.invoke.*;

public class Main {
    // Java method that C will call to compare two ints
    static int compare(MemorySegment a, MemorySegment b) {
        return Integer.compare(a.get(ValueLayout.JAVA_INT, 0), b.get(ValueLayout.JAVA_INT, 0));
    }

    public static void main(String[] args) throws Throwable {
        Linker linker = Linker.nativeLinker();
        AddressLayout intPointer = ValueLayout.ADDRESS.withTargetLayout(ValueLayout.JAVA_INT);

        MethodHandle qsort = linker.downcallHandle(
                linker.defaultLookup().find("qsort").orElseThrow(),
                FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_LONG,
                        ValueLayout.JAVA_LONG, ValueLayout.ADDRESS));
        MethodHandle comparator = MethodHandles.lookup().findStatic(Main.class, "compare",
                MethodType.methodType(int.class, MemorySegment.class, MemorySegment.class));

        try (Arena arena = Arena.ofConfined()) {
            // Turn the Java method into a C function pointer
            MemorySegment callback = linker.upcallStub(comparator,
                    FunctionDescriptor.of(ValueLayout.JAVA_INT, intPointer, intPointer), arena);
            MemorySegment data = arena.allocateFrom(ValueLayout.JAVA_INT, 5, 2, 9, 1, 7);
            qsort.invoke(data, 5L, 4L, callback);
            System.out.println(java.util.Arrays.toString(data.toArray(ValueLayout.JAVA_INT)));
        }
    }
}
