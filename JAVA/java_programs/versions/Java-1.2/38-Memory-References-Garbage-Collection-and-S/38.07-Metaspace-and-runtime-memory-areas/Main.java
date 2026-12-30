import java.lang.management.*;

public class Main {
    public static void main(String[] args) {
        // Print every memory pool of this JVM
        for (MemoryPoolMXBean pool : ManagementFactory.getMemoryPoolMXBeans()) {
            System.out.printf("%-35s %-15s %6d KB%n", pool.getName(), pool.getType(),
                    pool.getUsage().getUsed() / 1024);
        }
        // Limit class metadata with -XX:MaxMetaspaceSize=128m
    }
}
