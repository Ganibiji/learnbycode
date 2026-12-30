public class Main {
    public static void main(String[] args) {
        String table = """
                name\tqty
                pen \s
                ink\tmany "quoted" words
                triple: \"""
                """;
        System.out.print(table);

        String oneLine = """
                this long sentence is written on two source lines \
                but is one line at run time
                """;
        System.out.print(oneLine);

        // Trailing spaces are stripped unless protected by \s
        System.out.println("""
                a
                """.length() + " " + """
                a  \s
                """.length());
    }
}
