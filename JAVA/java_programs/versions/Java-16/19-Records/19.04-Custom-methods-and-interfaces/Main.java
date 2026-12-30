import java.util.*;

public class Main {
    record Version(int major, int minor) implements Comparable<Version> {
        // Records can hold static fields, methods and implement interfaces
        static final Comparator<Version> ORDER =
                Comparator.comparingInt(Version::major).thenComparingInt(Version::minor);

        static Version parse(String text) {
            String[] parts = text.split("\\.");
            return new Version(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }

        boolean isBreakingChangeFrom(Version old) { return major > old.major; }

        Version withMinor(int newMinor) { return new Version(major, newMinor); }   // "wither"

        @Override public int compareTo(Version other) { return ORDER.compare(this, other); }

        @Override public String toString() { return major + "." + minor; }
    }

    public static void main(String[] args) {
        List<Version> versions = new ArrayList<>(List.of(
                Version.parse("2.0"), Version.parse("1.9"), Version.parse("1.10")));
        Collections.sort(versions);
        System.out.println(versions);
        System.out.println(versions.get(2).isBreakingChangeFrom(versions.get(0)));
        System.out.println(versions.get(0).withMinor(11));
    }
}
