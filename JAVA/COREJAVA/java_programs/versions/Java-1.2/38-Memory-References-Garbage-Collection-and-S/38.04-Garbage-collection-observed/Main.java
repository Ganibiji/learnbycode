import java.lang.management.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<byte[]> survivors = new ArrayList<>();
        // Create much garbage and keep a little
        for (int i = 0; i < 200_000; i++) {
            byte[] shortLived = new byte[10_000];          // dies young
            if (i % 2_000 == 0) survivors.add(new byte[100_000]);
        }
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.println(gc.getName() + ": collections=" + gc.getCollectionCount()
                    + " time=" + gc.getCollectionTime() + "ms");
        }
        System.out.println("survivors: " + survivors.size());
        // Try: java -Xlog:gc -XX:+UseZGC Main.java
    }
}
