import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] scores = {70, 95, 60};
        System.out.println(scores[0] + " of " + scores.length);
        // Sort the array in place
        Arrays.sort(scores);
        System.out.println(Arrays.toString(scores));
        // A two-dimensional array: 2 rows, 3 columns
        int[][] grid = new int[2][3];
        grid[1][2] = 5;
        System.out.println(Arrays.deepToString(grid));
    }
}
