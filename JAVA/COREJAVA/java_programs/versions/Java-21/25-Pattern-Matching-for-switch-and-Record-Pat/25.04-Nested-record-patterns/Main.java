public class Main {
    // A tiny expression tree
    sealed interface Expr {}
    record Num(int value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Mul(Expr left, Expr right) implements Expr {}

    // Evaluate by matching each node type
    static int eval(Expr e) {
        return switch (e) {
            case Num(int v)          -> v;
            case Add(var l, var r)   -> eval(l) + eval(r);
            case Mul(var l, var r)   -> eval(l) * eval(r);
        };
    }

    // Nested patterns remove useless operations
    static Expr simplify(Expr e) {
        return switch (e) {
            case Add(Num(var zero), var r) when zero == 0 -> simplify(r);    // 0 + r
            case Mul(Num(var one), var r) when one == 1   -> simplify(r);    // 1 * r
            case Add(var l, var r) -> new Add(simplify(l), simplify(r));
            case Mul(var l, var r) -> new Mul(simplify(l), simplify(r));
            case Num n -> n;
        };
    }

    public static void main(String[] args) {
        Expr e = new Mul(new Num(1), new Add(new Num(0), new Add(new Num(2), new Num(3))));
        System.out.println(eval(e));
        System.out.println(simplify(e));
    }
}
