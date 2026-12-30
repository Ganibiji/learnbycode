public class Main {
    private int runs = 0;                // instance state is usable directly

    // An instance main method
    void main() {
        runs++;
        report();
    }

    void report() {
        IO.println("instance main, runs=" + runs);
    }
}
