package shop.money;

// A value type from the lowest module
public record Money(long paise) {
    @Override public String toString() { return "Rs " + paise / 100 + "." + String.format("%02d", paise % 100); }
}
