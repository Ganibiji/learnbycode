import java.util.*;

public class Main {
    static class LruCache<K, V> extends LinkedHashMap<K, V> {
        private final int limit;
        LruCache(int limit) {
            // Access order moves recently used entries to the end
            super(16, 0.75f, true);                  // true = order by access
            this.limit = limit;
        }
        @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > limit;
        }
    }

    public static void main(String[] args) {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "one");
        cache.put(2, "two");
        cache.get(1);                  // 1 becomes most recently used
        cache.put(3, "three");         // evicts 2
        System.out.println(cache.keySet());
    }
}
