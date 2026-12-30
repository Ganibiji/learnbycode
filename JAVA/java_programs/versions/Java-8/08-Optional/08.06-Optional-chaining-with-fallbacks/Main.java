import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {
    // Two data sources: a cache and a database
    static final Map<String, String> CACHE = Map.of("u1", "Asha(cache)");
    static final Map<String, String> DB = Map.of("u2", "Ben(db)");

    static Optional<String> fromCache(String id) { return Optional.ofNullable(CACHE.get(id)); }
    static Optional<String> fromDb(String id)    { return Optional.ofNullable(DB.get(id)); }

    // Try the cache first, then the database, then a default
    static String find(String id) {
        return fromCache(id)
                .or(() -> fromDb(id))          // only called when the cache misses
                .orElse("guest");
    }

    public static void main(String[] args) {
        System.out.println(find("u1"));
        System.out.println(find("u2"));
        System.out.println(find("u3"));

        // stream(): drop the empties from a batch lookup
        System.out.println(Stream.of("u1", "u9", "u2")
                .flatMap(id -> fromCache(id).or(() -> fromDb(id)).stream())
                .toList());
    }
}
