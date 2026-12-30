public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Runnable takes no input and returns nothing
        Runnable task = () -> System.out.println("running in " + Thread.currentThread().getName());

        task.run();                                  // ordinary call: runs on main

        Thread worker = new Thread(task, "worker-1");
        worker.start();                              // runs on the new thread
        worker.join();                               // wait, so the output order is fixed

        // A lambda passed straight to the Thread constructor
        Thread inline = new Thread(() -> {
            for (int step = 1; step <= 3; step++) {
                System.out.println("step " + step);
            }
        });
        inline.start();
        inline.join();
        System.out.println("done");
    }
}
