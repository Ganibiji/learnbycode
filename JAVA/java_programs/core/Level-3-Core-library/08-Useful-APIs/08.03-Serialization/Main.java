import java.io.*;

public class Main {
    record User(String name, int age) implements Serializable {}
    static class Login implements Serializable {
        String user = "asha";
        transient String password = "secret";
    }

    static Object copy(Object o) throws Exception {
        // Write the object into bytes, then read it back
        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) { out.writeObject(o); }
        try (var in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            return in.readObject();
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(copy(new User("Ravi", 30)));
        Login login = (Login) copy(new Login());
        System.out.println(login.user + " " + login.password);
    }
}
