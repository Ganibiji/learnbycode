import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<String> pages = new ArrayDeque<String>();

        // Used as a stack: last in, first out
        pages.push("home");
        pages.push("cart");
        pages.push("pay");
        System.out.println("back from " + pages.pop());

        // Used from the other end as well
        pages.addLast("help");
        System.out.println(pages.peekFirst() + " ... " + pages.peekLast());
        System.out.println(pages);
    }
}
