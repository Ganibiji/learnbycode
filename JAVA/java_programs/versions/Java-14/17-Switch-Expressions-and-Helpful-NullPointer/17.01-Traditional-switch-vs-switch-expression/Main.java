public class Main {
    // Old switch: a variable, case and break
    static int oldStyle(String size) {
        int price;
        switch (size) {
            case "S":
                price = 100;
                break;                 // forget this and S falls into M
            case "M":
                price = 150;
                break;
            default:
                price = 200;
        }
        return price;
    }

    static int newStyle(String size) {
        // Switch expression: returns the value directly
        return switch (size) {         // the switch IS the value
            case "S" -> 100;
            case "M" -> 150;
            default -> 200;
        };
    }

    public static void main(String[] args) {
        for (String s : new String[]{"S", "M", "XL"}) {
            System.out.println(s + " " + oldStyle(s) + " " + newStyle(s));
        }
    }
}
