import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // A function that manufactures tax calculators.
        Function<Double, UnaryOperator<Double>> taxFor =
                rate -> amount -> amount + amount * rate / 100;

        // Two calculators built from one factory
        UnaryOperator<Double> gst = taxFor.apply(18.0);
        UnaryOperator<Double> vat = taxFor.apply(5.0);

        System.out.println("GST on 1000 = " + gst.apply(1000.0));
        System.out.println("VAT on 1000 = " + vat.apply(1000.0));

        // Returning null or a ternary is fine as long as the type fits.
        Function<Integer, String> grade = score -> score >= 75 ? "distinction"
                : score >= 40 ? "pass" : "fail";
        System.out.println(grade.apply(82) + ", " + grade.apply(51) + ", " + grade.apply(12));
    }
}
