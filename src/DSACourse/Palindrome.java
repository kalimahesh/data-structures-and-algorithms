package DSACourse;

public class Palindrome {


    public static char getLower(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c - 'A' + 'a');
        }
        return c;
    }

    private static boolean isAlphaNumeric(char c) {
        if (c >= '0' && c <= '9' ||
                (c >= 'A' && c <= 'Z') ||
                (c >= 'a' && c <= 'z')

        ) {
            return true;
        }
        return false;
    }


    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            //skip special chars
            while (left < right && !isAlphaNumeric(s.charAt(left))) {
                    left++;
                }

            while (left < right && !isAlphaNumeric(s.charAt(right))) {
                right --;
            }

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

        String s = "abba";
        Palindrome palindrome = new Palindrome();
        System.out.println(palindrome.isPalindrome(s));
    }
}
