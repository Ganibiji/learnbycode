import java.util.Optional;

public class Main {
    // Accepts only 6-character coupons that start with SAVE
    static String check(String coupon) {
        return Optional.ofNullable(coupon)
                .map(String::strip)
                .filter(c -> c.length() == 6)
                .filter(c -> c.startsWith("SAVE"))
                .map(c -> "accepted " + c)
                .orElse("rejected");
    }

    public static void main(String[] args) {
        System.out.println(check(" SAVE10 "));
        System.out.println(check("SAVE100"));
        System.out.println(check("FREE10"));
        System.out.println(check(null));
    }
}
