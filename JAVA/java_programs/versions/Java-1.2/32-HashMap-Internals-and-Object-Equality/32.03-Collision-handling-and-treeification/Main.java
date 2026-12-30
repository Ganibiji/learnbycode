public class Main {
    static int comparisons;

    // All keys collide, so the bucket becomes a tree
    record BadKey(int id) implements Comparable<BadKey> {
        @Override public int hashCode() { return 42; }          // worst possible hash
        @Override public boolean equals(Object o) {
            comparisons++;
            return o instanceof BadKey k && k.id == id;
        }
        @Override public int compareTo(BadKey o) {
            comparisons++;
            return Integer.compare(id, o.id);
        }
    }

    public static void main(String[] args) {
        var map = new java.util.HashMap<BadKey, Integer>();
        for (int i = 0; i < 10_000; i++) map.put(new BadKey(i), i);

        // Count how much work one lookup needs
        comparisons = 0;
        System.out.println(map.get(new BadKey(9_999)));
        System.out.println("comparisons under 100 thanks to the tree: " + (comparisons < 100));
    }
}
