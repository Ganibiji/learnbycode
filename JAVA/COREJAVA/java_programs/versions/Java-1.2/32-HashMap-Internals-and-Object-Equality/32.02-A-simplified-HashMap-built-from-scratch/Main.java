public class Main {
    static class MiniMap<K, V> {
        // Each bucket is a linked list of nodes
        static class Node<K, V> {
            final K key; V value; Node<K, V> next;
            Node(K k, V v, Node<K, V> n) { key = k; value = v; next = n; }
        }
        @SuppressWarnings("unchecked")
        private Node<K, V>[] table = (Node<K, V>[]) new Node[4];
        private int size;

        private int index(K key, int length) {
            int h = key.hashCode();
            return (h ^ (h >>> 16)) & (length - 1);
        }

        V put(K key, V value) {
            // Walk the bucket looking for the same key
            int i = index(key, table.length);
            for (Node<K, V> n = table[i]; n != null; n = n.next) {
                if (n.key.equals(key)) {                // existing key: replace
                    V old = n.value; n.value = value; return old;
                }
            }
            table[i] = new Node<>(key, value, table[i]);
            if (++size > table.length * 0.75) resize();
            return null;
        }

        // Find the bucket, then compare with equals
        V get(K key) {
            for (Node<K, V> n = table[index(key, table.length)]; n != null; n = n.next) {
                if (n.key.equals(key)) return n.value;
            }
            return null;
        }

        @SuppressWarnings("unchecked")
        private void resize() {
            Node<K, V>[] bigger = (Node<K, V>[]) new Node[table.length * 2];
            for (Node<K, V> head : table) {
                for (Node<K, V> n = head; n != null; n = n.next) {
                    int i = index(n.key, bigger.length);
                    bigger[i] = new Node<>(n.key, n.value, bigger[i]);
                }
            }
            table = bigger;
            System.out.println("resized to " + table.length);
        }
    }

    public static void main(String[] args) {
        MiniMap<String, Integer> map = new MiniMap<>();
        String[] keys = {"a", "b", "c", "d", "e", "f", "g"};
        for (int i = 0; i < keys.length; i++) map.put(keys[i], i);
        System.out.println(map.put("a", 100));
        System.out.println(map.get("a") + " " + map.get("g") + " " + map.get("z"));
    }
}
