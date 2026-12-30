public class Main {
    /* Lombok equivalent (needs the Lombok library on the build path):
         @Value @Builder
         class User { String name; String city; boolean active; }
       Records need no dependency, but have no generated builder or setters. */
    // A record with a hand-written builder
    record User(String name, String city, boolean active) {
        static Builder builder() { return new Builder(); }

        static class Builder {
            private String name;
            private String city = "unknown";
            private boolean active = true;
            Builder name(String v)    { name = v; return this; }
            Builder city(String v)    { city = v; return this; }
            Builder active(boolean v) { active = v; return this; }
            User build()              { return new User(name, city, active); }
        }
    }

    public static void main(String[] args) {
        System.out.println(User.builder().name("Asha").city("Pune").build());
        System.out.println(User.builder().name("Ben").active(false).build());
    }
}
