import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static class UserEntity {                                   // mutable persistence object
        long id; String name; String passwordHash; String country;
        UserEntity(long id, String name, String hash, String country) {
            this.id = id; this.name = name; this.passwordHash = hash; this.country = country;
        }
    }

    record UserDto(long id, String name) {                      // what the API exposes
        static UserDto from(UserEntity e) { return new UserDto(e.id, e.name); }
    }

    public static void main(String[] args) {
        List<UserEntity> rows = List.of(
                new UserEntity(1, "Asha", "x9$", "IN"),
                new UserEntity(2, "Ben", "p0!", "UK"),
                new UserEntity(3, "Chen", "q1?", "IN"));

        // Map entities to DTOs
        System.out.println(rows.stream().map(UserDto::from).toList());   // no password leaks

        record Key(String country) {}                                   // local record
        // Group by a record used as a key
        var byCountry = rows.stream().collect(Collectors.groupingBy(
                e -> new Key(e.country), LinkedHashMap::new,
                Collectors.mapping(UserDto::from, Collectors.toList())));
        byCountry.forEach((k, v) -> System.out.println(k.country() + " " + v.size()));
    }
}
