public class Main {
    public static void main(String[] args) {
        String[] samples = {"", "   ", "\t\n", "\u2003", " a "};   // \u2003 = em space
        // Compare the three "is it empty" checks
        for (String s : samples) {
            System.out.printf("length=%d isEmpty=%-5b isBlank=%-5b trimEmpty=%b%n",
                    s.length(), s.isEmpty(), s.isBlank(), s.trim().isEmpty());
        }
    }
}
