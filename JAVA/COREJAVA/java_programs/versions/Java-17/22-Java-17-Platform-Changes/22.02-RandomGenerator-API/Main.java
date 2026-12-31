import java.util.Random;
import java.util.SplittableRandom;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

public class Main {
    // Accepts any random generator
    static int[] roll(RandomGenerator g, int n) {
        return g.ints(n, 1, 7).toArray();            // same methods on every generator
    }

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(roll(new Random(42), 5)));
        System.out.println(java.util.Arrays.toString(roll(new Random(42), 5)));   // same seed
        System.out.println(roll(new SplittableRandom(1), 3).length);

        // Choose an algorithm by name
        var factory = RandomGeneratorFactory.of("L64X128MixRandom");
        RandomGenerator a = factory.create(7);
        RandomGenerator b = factory.create(7);
        System.out.println(a.nextLong() == b.nextLong());
        System.out.println(factory.isSplittable() + " " + factory.group());

        double d = RandomGenerator.getDefault().nextDouble(10, 20);
        System.out.println(d >= 10 && d < 20);
    }
}
