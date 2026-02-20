package ProblemSolving;

/**
 * LeetCode 125: Valid Palindrome
 * 
 * Problem: Given a string, determine if it's a valid palindrome.
 * Consider only alphanumeric characters and ignore case.
 * Skip non-alphanumeric characters.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * 
 * Example: "A man, a plan, a canal: Panama" -> true
 * Example: "race a car" -> false
 */
public class Palindrome {

    /**
     * Converts uppercase letter to lowercase.
     * 
     * @param c character to convert
     * @return lowercase equivalent or original if not uppercase
     */
    public static char getLower(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c - 'A' + 'a');
        }
        return c;
    }

    /**
     * Checks if character is alphanumeric (0-9, A-Z, a-z).
     * 
     * @param c character to check
     * @return true if alphanumeric, false otherwise
     */
    private static boolean isAlphaNumeric(char c) {
        return (c >= '0' && c <= '9') ||
               (c >= 'A' && c <= 'Z') ||
               (c >= 'a' && c <= 'z');
    }

    /**
     * Validates if string is a palindrome using two-pointer technique.
     * Skips non-alphanumeric characters and compares case-insensitively.
     * 
     * @param s string to validate
     * @return true if s is valid palindrome, false otherwise
     */
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric characters from left
            while (left < right && !isAlphaNumeric(s.charAt(left))) {
                left++;
            }

            // Skip non-alphanumeric characters from right
            while (left < right && !isAlphaNumeric(s.charAt(right))) {
                right--;
            }

            // Compare characters (case-insensitive)
            char l = getLower(s.charAt(left));
            char r = getLower(s.charAt(right));

            if (l != r) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
    
    public static void main(String[] args) {
        Palindrome palindrome = new Palindrome();
        
        String test1 = "A man, a plan, a canal: Panama";
        String test2 = "race a car";
        String test3 = " ";
        
        System.out.println("Test 1 (\"" + test1 + "\"): " + palindrome.isPalindrome(test1));
        System.out.println("Test 2 (\"" + test2 + "\"): " + palindrome.isPalindrome(test2));
        System.out.println("Test 3 (\"" + test3 + "\"): " + palindrome.isPalindrome(test3));
    }
}
