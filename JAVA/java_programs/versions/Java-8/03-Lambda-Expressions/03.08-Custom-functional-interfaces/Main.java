public class Main {
    @FunctionalInterface
    interface DiscountPolicy {
        double apply(double total);                       // the single abstract method

        default DiscountPolicy then(DiscountPolicy next) { // default methods are allowed
            return total -> next.apply(this.apply(total));
        }

        // A policy that changes nothing
        static DiscountPolicy none() { return total -> total; }
    }

    // The rule is passed in as a parameter
    static double checkout(double total, DiscountPolicy policy) {
        return policy.apply(total);
    }

    public static void main(String[] args) {
        // Two concrete discounts written as lambdas
        DiscountPolicy tenPercent = total -> total * 0.90;
        DiscountPolicy flat100 = total -> Math.max(0, total - 100);

        System.out.println(checkout(1000, DiscountPolicy.none()));
        System.out.println(checkout(1000, tenPercent));
        System.out.println(checkout(1000, tenPercent.then(flat100)));  // 900 then -100
        System.out.println(checkout(1000, flat100.then(tenPercent)));  // order matters
    }
}
