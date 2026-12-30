public class Main {
    enum Size {
        SMALL(100), LARGE(180);
        final int price;
        Size(int price) { this.price = price; }
    }
    record Order(String item, Size size) {}

    public static void main(String[] args) {
        // Create a record and read its parts
        Order order = new Order("Coffee", Size.LARGE);
        System.out.println(order);
        System.out.println(order.item() + " costs " + order.size().price);
        for (Size s : Size.values()) System.out.println(s.ordinal() + " " + s);
    }
}
