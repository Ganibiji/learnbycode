public class Main {
    static class Account {
        private long balance;
        private final Object auditLock = new Object();
        private int audits;

        synchronized void deposit(long amount) { balance += amount; }     // locks 'this'
        synchronized long balance() { return balance; }

        void audit() {
            synchronized (auditLock) { audits++; }                        // separate, narrower lock
        }

        synchronized void depositTwice(long amount) {
            deposit(amount);                                              // reentrant: no self-deadlock
            deposit(amount);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < threads.length; i++) {
            // Ten threads update the same account
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) { account.depositTwice(1); account.audit(); }
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        System.out.println(account.balance() + " " + account.audits);
    }
}
