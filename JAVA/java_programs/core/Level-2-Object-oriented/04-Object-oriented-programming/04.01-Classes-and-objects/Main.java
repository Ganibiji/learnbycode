public class Main {
    public static void main(String[] args) {
        // Create two objects
        Car a = new Car("Swift", 40);
        Car b = new Car("City");
        a.speedUp(20);
        System.out.println(a.info());
        System.out.println(b.info());
    }
}

class Car {
    private final String model;
    private int speed;

    Car(String model, int speed) {
        this.model = model;
        this.speed = speed;
    }
    Car(String model) { this(model, 0); }   // one constructor calls another

    void speedUp(int by) { speed += by; }
    String info() { return model + " at " + speed + " km/h"; }
}
