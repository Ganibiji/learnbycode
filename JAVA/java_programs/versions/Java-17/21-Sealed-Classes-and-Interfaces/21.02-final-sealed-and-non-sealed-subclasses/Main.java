public class Main {
    // Each subclass must say: final, sealed or non-sealed
    static sealed class Account permits Savings, Current, External {}

    static final class Savings extends Account {}                 // closed

    static sealed class Current extends Account permits Premium {} // restricted again
    static final class Premium extends Current {}

    static non-sealed class External extends Account {}           // open for plug-ins
    static class PartnerWallet extends External {}                // anyone may extend External

    static String kind(Account a) {
        if (a instanceof Premium)  return "premium current";
        if (a instanceof Current)  return "current";
        if (a instanceof Savings)  return "savings";
        if (a instanceof External) return "external";
        return "plain account";                                   // Account is not abstract
    }

    public static void main(String[] args) {
        for (Account a : new Account[]{new Savings(), new Premium(), new PartnerWallet(), new Account()}) {
            System.out.println(a.getClass().getSimpleName() + ": " + kind(a));
        }
    }
}
