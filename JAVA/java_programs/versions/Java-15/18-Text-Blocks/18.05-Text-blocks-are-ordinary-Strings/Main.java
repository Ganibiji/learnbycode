public class Main {
    public static void main(String[] args) {
        // A text block is an ordinary String
        String block = """
                hello""";
        String literal = "hello";

        System.out.println(block.equals(literal));
        System.out.println(block == literal);           // same constant in the string pool
        System.out.println(block.toUpperCase() + block.length());
    }
}
