public class Main {
    // Makes the spaces and line ends visible
    static void show(String block) {
        System.out.println(block.replace(' ', '.').replace("\n", "|\n"));
    }

    public static void main(String[] args) {
        // The leftmost line or closing quotes set the margin
        show("""
            margin at content
              two extra
            """);
        show("""
            closing delimiter moved left
        """);                                        // 4 spaces are kept
        show("""
            no trailing newline""");
        show("""
            indented by method
            """.indent(3));
    }
}
