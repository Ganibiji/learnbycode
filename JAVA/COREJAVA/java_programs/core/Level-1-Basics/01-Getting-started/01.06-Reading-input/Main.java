import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Read from the keyboard
        Scanner in = new Scanner(System.in);
        System.out.println("Name?");
        String name = in.nextLine();
        System.out.println("Age?");
        int age = in.nextInt();
        System.out.println(name + " will be " + (age + 1) + " next year");
    }
}
