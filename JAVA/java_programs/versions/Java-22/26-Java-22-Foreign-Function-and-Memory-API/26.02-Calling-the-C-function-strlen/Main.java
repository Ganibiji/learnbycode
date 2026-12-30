import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;

public class Main {
    public static void main(String[] args) throws Throwable {
        Linker linker = Linker.nativeLinker();
        // Find the C function and describe its signature
        MethodHandle strlen = linker.downcallHandle(
                linker.defaultLookup().find("strlen").orElseThrow(),     // from the C library
                FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS));

        try (Arena arena = Arena.ofConfined()) {
            // Copy the Java string into native memory
            MemorySegment text = arena.allocateFrom("foreign function");  // NUL-terminated UTF-8
            long length = (long) strlen.invokeExact(text);
            System.out.println("strlen = " + length);
        }
    }
}
