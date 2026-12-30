public class Main {
    public static void main(String[] args) {
        String s = "  Core Java  ";
        // trim returns a new string, s is unchanged
        String t = s.trim();
        System.out.println(t.toUpperCase() + " " + t.length() + " " + t.charAt(0));
        System.out.println(t.substring(5) + " " + t.contains("ore"));
        System.out.println(String.join("-", t.split(" ")));
        String a = new String("hi"), b = new String("hi");
        System.out.println((a == b) + " " + a.equals(b));
        // StringBuilder changes the same object
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) sb.append(i).append(',');
        System.out.println(sb);
    }
}
