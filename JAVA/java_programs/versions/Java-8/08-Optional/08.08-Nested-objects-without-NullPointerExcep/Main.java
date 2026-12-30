import java.util.Optional;

public class Main {
    // Nested data where any level can be null
    record City(String name) {}
    record Address(City city) {}
    record Customer(Address address) {}

    // Walks the chain safely without if (x != null) checks
    static String cityOf(Customer customer) {
        return Optional.ofNullable(customer)
                .map(Customer::address)
                .map(Address::city)
                .map(City::name)
                .map(String::toUpperCase)
                .orElse("UNKNOWN");
    }

    public static void main(String[] args) {
        System.out.println(cityOf(new Customer(new Address(new City("Pune")))));
        System.out.println(cityOf(new Customer(new Address(null))));
        System.out.println(cityOf(new Customer(null)));
        System.out.println(cityOf(null));
    }
}
