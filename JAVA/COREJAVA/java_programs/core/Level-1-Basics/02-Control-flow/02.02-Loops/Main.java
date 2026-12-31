public class Main {
    public static void main(String[] args) {
        // Skips 2 and stops at 5
        for (int i = 1; i <= 5; i++) {
            if (i == 2) continue;
            if (i == 5) break;
            System.out.println("for " + i);
        }
        int n = 0;
        while (n < 2) System.out.println("while " + n++);
        do { System.out.println("runs once"); } while (false);
        // for-each visits every item
        for (String city : new String[] {"Pune", "Delhi"}) System.out.println(city);
    }
}
