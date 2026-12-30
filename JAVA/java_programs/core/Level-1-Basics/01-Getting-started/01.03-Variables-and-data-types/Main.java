public class Main {
    public static void main(String[] args) {
        int age = 25;
        long population = 8_000_000_000L;
        double price = 99.5;
        char grade = 'A';
        boolean active = true;
        String name = "Ravi";          // reference type
        final double PI = 3.14159;     // cannot be reassigned
        // Print the values
        System.out.println(name + " " + age + " " + grade + " " + active);
        System.out.println(population + " " + price + " " + PI);
        System.out.println("int range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
    }
}
