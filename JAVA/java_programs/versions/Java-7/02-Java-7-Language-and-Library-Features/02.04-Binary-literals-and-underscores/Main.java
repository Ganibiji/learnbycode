public class Main {
    public static void main(String[] args) {
        int million = 1_000_000;          // underscores are ignored by the compiler
        long card = 1234_5678_9012_3456L;
        int flags = 0b1010_0001;          // binary literal
        int color = 0xFF_88_00;

        System.out.println(million);
        System.out.println(card);
        System.out.println(flags);
        System.out.println(Integer.toBinaryString(flags));
        System.out.println(color);
    }
}
