public class Main {
    static void withdraw(int balance, int amount) throws InsufficientFunds {
        if (amount > balance) throw new InsufficientFunds("short by " + (amount - balance));
    }

    public static void main(String[] args) {
        // The door is closed automatically
        try (Door door = new Door()) {
            withdraw(100, 150);
        } catch (InsufficientFunds e) {
            System.out.println(e.getMessage());
        }
    }
}

class InsufficientFunds extends Exception {
    InsufficientFunds(String message) { super(message); }
}

class Door implements AutoCloseable {
    Door() { System.out.println("open"); }
    @Override public void close() { System.out.println("closed"); }
}
