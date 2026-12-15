// Exercise 1: Palindromes using Recursion
public class Exercise1_PalindromeRecursion {

    // Recursive method: checks if the word is a palindrome
    public static boolean testPalindrome(String s) {
        if (s == null) return false;
        int[] chars = s.codePoints().toArray(); // Compare Unicode code points.
        return checkPalindrome(chars, 0, chars.length - 1);
    }

    private static boolean checkPalindrome(int[] chars, int left, int right) {
        // Bound recursive depth for long input while preserving exact comparisons.
        while (right - left > 1024) {
            if (chars[left++] != chars[right--]) return false;
        }
        // Base case: zero or one character left — it's a palindrome
        if (left >= right) {
            return true;
        }
        // If outer characters don't match, not a palindrome
        if (chars[left] != chars[right]) {
            return false;
        }
        // Recurse inward
        return checkPalindrome(chars, left + 1, right - 1);
    }

    public static void main(String[] args) {
        String[] words = {"radar", "ere", "hello", "level", "world", "racecar"};

        for (String word : words) {
            System.out.printf("\"%s\" is%s a palindrome.%n",
                    word, testPalindrome(word) ? "" : " NOT");
        }
    }
}
