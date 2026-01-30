package leetcode;

public class Integerreverse {
    public static int getIntegerReverse(int input) {
        int temp;
        int out=0;
        while (input != 0) {
            temp = input % 10;//1
            input /= 10;//32
            // Check for overflow before adding the digit to reversed
            if (out > Integer.MAX_VALUE / 10 || (out == Integer.MAX_VALUE / 10 && temp > 7)) {
                return 0;  // Overflow for positive numbers
            }
            if (out < Integer.MIN_VALUE / 10 || (out == Integer.MIN_VALUE / 10 && temp < -8)) {
                return 0;  // Overflow for negative numbers
            }
            out= out*10+temp;


        }
        System.out.println(out);
        return out;
    }

    public static void main(String[] args) {
   getIntegerReverse(1534236469);
    }
}
