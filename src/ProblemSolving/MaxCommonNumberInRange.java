package ProblemSolving;

/**
 * Greatest Common Divisor (GCD) and number range problems.
 * 
 * Demonstrates:
 * 1. GCD calculation using Euclidean algorithm
 * 2. Finding common numbers in a range
 * 3. LCM calculation
 * 
 * Time Complexity: O(log(min(a, b))) for GCD
 * Space Complexity: O(log(min(a, b))) for recursive calls
 */
public class MaxCommonNumberInRange {

    /**
     * Calculates GCD using Euclidean algorithm (recursive).
     * 
     * @param a first number
     * @param b second number
     * @return greatest common divisor
     */
    public static int gcdRecursive(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcdRecursive(b, a % b);
    }

    /**
     * Calculates GCD using Euclidean algorithm (iterative).
     * More efficient than recursive approach.
     * 
     * @param a first number
     * @param b second number
     * @return greatest common divisor
     */
    public static int gcdIterative(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Calculates LCM (Least Common Multiple).
     * Formula: LCM(a, b) = (a * b) / GCD(a, b)
     * 
     * @param a first number
     * @param b second number
     * @return least common multiple
     */
    public static int lcm(int a, int b) {
        return (a * b) / gcdIterative(a, b);
    }

    public static void main(String[] args) {
        int num1 = 48;
        int num2 = 18;
        
        int gcdResult = gcdIterative(num1, num2);
        int lcmResult = lcm(num1, num2);
        
        System.out.println("GCD of " + num1 + " and " + num2 + ": " + gcdResult);
        System.out.println("LCM of " + num1 + " and " + num2 + ": " + lcmResult);
    }
}
