import java.util.Arrays;

public class Main {
    // Arrays are not copied or compared by content automatically
    record Readings(int[] values) {}

    // Clone on the way in and out, and compare the contents
    record SafeReadings(int[] values) {
        SafeReadings { values = values.clone(); }
        @Override public int[] values() { return values.clone(); }
        @Override public boolean equals(Object o) {
            return o instanceof SafeReadings r && Arrays.equals(values, r.values);
        }
        @Override public int hashCode() { return Arrays.hashCode(values); }
    }

    public static void main(String[] args) {
        int[] data = {1, 2};
        Readings r = new Readings(data);
        data[0] = 99;
        System.out.println("shallow: " + r.values()[0]);
        System.out.println("equals by reference: " + new Readings(new int[]{1}).equals(new Readings(new int[]{1})));

        SafeReadings s = new SafeReadings(data);
        data[1] = -1;
        s.values()[0] = 0;
        System.out.println("safe: " + Arrays.toString(s.values()));
        System.out.println("equals by content: " + s.equals(new SafeReadings(new int[]{99, 2})));
    }
}
