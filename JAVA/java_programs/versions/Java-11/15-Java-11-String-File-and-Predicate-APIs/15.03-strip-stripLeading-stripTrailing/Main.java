public class Main {
    public static void main(String[] args) {
        String s = "\u2003 value \u2003";                // em spaces around ordinary spaces
        // strip() understands Unicode spaces, trim() does not
        System.out.println("[" + s.strip() + "]");
        System.out.println(s.stripLeading().length());
        System.out.println(s.stripTrailing().length());
        System.out.println(s.trim().length() + " (trim keeps the em spaces)");
        System.out.println("[" + "  x  ".stripLeading() + "]");
        System.out.println("[" + "  x  ".stripTrailing() + "]");
    }
}
