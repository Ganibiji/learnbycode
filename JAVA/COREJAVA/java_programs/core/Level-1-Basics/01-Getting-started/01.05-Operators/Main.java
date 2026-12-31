public class Main {
    public static void main(String[] args) {
        int a = 17, b = 5;
        // Integer division, remainder and decimal division
        System.out.println((a / b) + " " + (a % b) + " " + (a / 5.0));
        System.out.println(a > b && b > 0);
        int x = 5;
        System.out.println(x++ + " then " + x);   // use, then add
        System.out.println(++x);                  // add, then use
        x += 3;
        System.out.println(x > 5 ? "big" : "small");
    }
}
