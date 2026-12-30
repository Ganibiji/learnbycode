public class Main {
    // Only the listed classes may extend Vehicle
    static abstract sealed class Vehicle permits Car, Truck {
        abstract int wheels();
    }
    static final class Car extends Vehicle {
        int wheels() { return 4; }
    }
    static final class Truck extends Vehicle {
        int wheels() { return 10; }
    }
    // static final class Bike extends Vehicle {}   // compile error: not permitted

    public static void main(String[] args) {
        for (Vehicle v : new Vehicle[]{new Car(), new Truck()}) {
            System.out.println(v.getClass().getSimpleName() + " " + v.wheels());
        }
        // Sealed information is available at run time
        System.out.println(Vehicle.class.isSealed());
        for (Class<?> c : Vehicle.class.getPermittedSubclasses()) {
            System.out.println("permitted: " + c.getSimpleName());
        }
    }
}
