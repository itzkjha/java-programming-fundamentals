// Exercise 4: Generic maximum method

public class MaximumDemo {

    public static void main(String[] args) {
        System.out.printf("Maximum of %d, %d, %d is %d%n",
                3, 4, 5, maximum(3, 4, 5));

        System.out.printf("Maximum of %.1f, %.1f, %.1f is %.1f%n",
                6.6, 8.8, 7.7, maximum(6.6, 8.8, 7.7));

        System.out.printf("Maximum of %s, %s, %s is %s%n",
                "pear", "apple", "orange", maximum("pear", "apple", "orange"));
    }

    // T must implement Comparable so we can use compareTo()
    public static <T extends Comparable<? super T>> T maximum(T a, T b, T c) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        java.util.Objects.requireNonNull(c, "c");
        T max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }
}
