import java.util.ArrayList;

class PositiveNegative {
    public static void main(String[] args) {
        // Check the sign of a number.
        int n = -5;
        if (n > 0) System.out.println("Positive");
        else if (n < 0) System.out.println("Negative");
        else System.out.println("Zero");

        // Count positive and negative numbers.
        int[] numbers = {3, -2, 0, 5, -7};
        int positive = 0, negative = 0;
        for (int x : numbers) {
            if (x > 0) positive++;
            else if (x < 0) negative++;
        }
        System.out.println(positive + " " + negative);

        // Separate numbers into two lists.
        ArrayList<Integer> positives = new ArrayList<>();
        ArrayList<Integer> negatives = new ArrayList<>();
        for (int x : numbers) {
            if (x > 0) positives.add(x);
            else if (x < 0) negatives.add(x);
        }
        System.out.println(positives + " " + negatives);
    }

}
