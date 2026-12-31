import java.util.*;

public class Main {
    static class Key {
        String name;
        Key(String name) { this.name = name; }
        @Override public boolean equals(Object o) { return o instanceof Key k && k.name.equals(name); }
        @Override public int hashCode() { return name.hashCode(); }
    }

    public static void main(String[] args) {
        Map<Key, String> map = new HashMap<>();
        Key key = new Key("old");
        map.put(key, "value");

        // Never change a key while it is in a map
        key.name = "new";                                   // hash changes while in the map
        System.out.println(map.get(key));                   // wrong bucket now
        System.out.println(map.get(new Key("old")));        // right bucket, equals fails
        System.out.println(map.size() + " entry is still there, unreachable by key");
    }
}
