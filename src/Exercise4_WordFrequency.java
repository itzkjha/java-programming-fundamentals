import java.util.TreeMap;
import java.util.Locale;
import java.text.Normalizer;
import java.util.Map;
import java.util.Scanner;

/**
 * Exercise 4 (Chapter 16)
 * Word Frequency Counter using a sorted map
 * Reads a string of text, treats punctuation as word boundaries, converts to lowercase,
 * and counts how many times each word appears.
 *
 * Example Input:  "Hello world! Hello everyone. Welcome to the world of programming."
 * Example Output:
 *   Hello: 2
 *   world: 2
 *   everyone: 1
 *   ...
 */
public class Exercise4_WordFrequency {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a line of text: ");
        if (!input.hasNextLine()) {
            System.out.println("No input supplied.");
            return;
        }
        String line = input.nextLine();

        // Normalize Unicode and use locale-independent case conversion.
        String cleaned = Normalizer.normalize(line, Normalizer.Form.NFC)
                .toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{M}]+", " ");

        // Split into individual words by whitespace
        String[] words = cleaned.split("\\s+");

        // Sorted output makes results deterministic.
        Map<String, Integer> wordCount = new TreeMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                // If the word already exists, increment; otherwise start at 1
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        // Display the results
        System.out.println("\nWord Frequencies:");
        System.out.println("-----------------");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.printf("%-15s : %d%n", entry.getKey(), entry.getValue());
        }

        input.close();
    }
}

/*
 * Sample Run:
 * Enter a line of text: Hello world! Hello everyone. Welcome to the world of programming.
 *
 * Word Frequencies:
 * -----------------
 * hello           : 2
 * world           : 2
 * everyone        : 1
 * welcome         : 1
 * to              : 1
 * the             : 1
 * of              : 1
 * programming     : 1
 */
