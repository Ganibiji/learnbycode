public class Main {
    static class Account {
        final long balance;
        Account(long balance) {
            this.balance = balance;
            describe();                       // overridable call: sees subclass fields
        }
        void describe() {}
    }

    static class Savings extends Account {
        final String owner;

        Savings(String owner, long balance) {
            // Since Java 25, checks can run before super()
            if (balance < 0) {                               // runs BEFORE super
                throw new IllegalArgumentException("negative balance");
            }
            var cleaned = owner.strip();
            this.owner = cleaned;                            // assign own field before super
            super(balance);
        }

        @Override void describe() {
            System.out.println("created for " + owner + " with " + balance);
        }
    }

    public static void main(String[] args) {
        new Savings("  Asha ", 500);
        try {
            new Savings("Ben", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
