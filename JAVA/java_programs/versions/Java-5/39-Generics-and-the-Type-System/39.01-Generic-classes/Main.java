public class Main {
    // A generic class with two type parameters
    static class Pair<L, R> {
        private final L left; private final R right;
        Pair(L left, R right) { this.left = left; this.right = right; }
        L left() { return left; }
        R right() { return right; }
        Pair<R, L> swap() { return new Pair<>(right, left); }
        @Override public String toString() { return "(" + left + ", " + right + ")"; }
    }

    sealed interface Response<T> {}
    record Ok<T>(T body) implements Response<T> {}

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 30);
        System.out.println(p + " " + p.swap());
        int n = p.right() + 1;                      // no cast
        System.out.println(n);
        System.out.println(new Ok<>(p.left()));
    }
}
