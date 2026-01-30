package leetcode.stack;

import java.util.Stack;

public class ValidParenthesis {

    public static boolean isValid(String s) {
        Stack<Character> charStack = new Stack<>();


        for (char ch : s.toCharArray()) {
            // If it's an opening bracket, push it
            if (ch == '(' || ch == '{' || ch == '[') {
                charStack.push(ch);
            } else {
                // If stack is empty or doesn't match, invalid
                if (charStack.isEmpty()) return false;
                char top = charStack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        String input = "{[()]}";

       boolean isValid =  isValid(input);
       if (isValid){
           System.out.println("valid");
       }else {
           System.out.println("invalid");
       }
    }
}
