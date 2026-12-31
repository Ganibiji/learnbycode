public class Main {
    static int spread(Object key) {
        // How HashMap turns a key into a bucket number
        int h = key.hashCode();
        return h ^ (h >>> 16);                  // mix high bits into low bits
    }

    public static void main(String[] args) {
        int capacity = 16;
        for (String key : new String[]{"apple", "banana", "cherry", "Aa", "BB"}) {
            int index = (capacity - 1) & spread(key);
            System.out.printf("%-7s hashCode=%-11d bucket=%d%n", key, key.hashCode(), index);
        }
        System.out.println("Aa and BB collide: " + ("Aa".hashCode() == "BB".hashCode()));
    }
}
