import java.lang.management.ManagementFactory;

public class Main {
    public static void main(String[] args) {
        // Ask the running JVM about itself
        Runtime rt = Runtime.getRuntime();
        System.out.println("VM: " + System.getProperty("java.vm.name") + " " + Runtime.version());
        System.out.println("cores: " + rt.availableProcessors());
        System.out.println("max heap MB: " + rt.maxMemory() / (1024 * 1024));
        System.out.println("loaded classes: " + ManagementFactory.getClassLoadingMXBean().getLoadedClassCount());
        ManagementFactory.getGarbageCollectorMXBeans().forEach(gc -> System.out.println("collector: " + gc.getName()));
        ManagementFactory.getMemoryPoolMXBeans().forEach(p -> System.out.println("pool: " + p.getName()));
    }
}
