import java.util.Optional;

public class Main {
    // email may be null, so it is exposed as an Optional
    record User(String name, String email) {
        Optional<String> contact() { return Optional.ofNullable(email); }
    }

    public static void main(String[] args) {
        Optional<User> user = Optional.of(new User("Asha", "asha@acme.com"));

        Optional<Optional<String>> nested = user.map(User::contact);    // double wrapping
        Optional<String> flat = user.flatMap(User::contact);           // single wrapping
        System.out.println(nested);
        System.out.println(flat);

        // map turns a null result into empty
        System.out.println(Optional.of(new User("Ben", null)).map(User::email));
        System.out.println(user.map(User::name).map(String::length));
    }
}
