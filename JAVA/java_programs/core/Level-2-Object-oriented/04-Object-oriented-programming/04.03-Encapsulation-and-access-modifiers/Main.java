public class Main {
    public static void main(String[] args) {
        Account account = new Account();
        account.deposit(500);
        try {
            // This is rejected, so the balance does not change
            account.deposit(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Balance: " + account.getBalance());
    }
}

class Account {
    private int balance;
    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        balance += amount;
    }
    public int getBalance() { return balance; }
}
