package leetcode;

import java.util.Arrays;

public class PrintOccurence {
    static String getCommonPrefix(String[] input) { //{"mahi","mani"}
        String output = "";
        int length = input[0].length(); // find length of 1st string that is compared with rest of the strings
        for (int i = 0; i < length; i++) {
            String currentSubString = input[0].substring(0, i + 1); // mahi = m ma mah mahi = loop 4 times
            boolean valid = isCommanChar(currentSubString, input);
            if (valid) {
                output = currentSubString;
            }
        }
        return output;
    }

    private static boolean isCommanChar(String charInput, String[] inputStrings) {
        for (int i = 0; i < inputStrings.length; i++) {
            if (!inputStrings[i].startsWith(charInput)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] input = {"flower","flow","flight"};
        String output = getCommonPrefix(input);
        System.out.println(output);
    }
}
