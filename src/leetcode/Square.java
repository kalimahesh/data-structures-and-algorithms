package leetcode;

/**
 * LeetCode 69: Sqrt(x)
 * 
 * Problem: Compute and return the square root of x.
 * If x is not a perfect square, return the floor of the square root.
 * 
 * Time Complexity: O(1) - using Math.sqrt()
 * Space Complexity: O(1)
 */
public class Square {

    /**
     * Calculates the integer square root of x.
     * 
     * @param x the number to find square root for
     * @return the floor of the square root
     */
    public int mySqrt(int x) {
        return (int) Math.sqrt(x);
    }

    public static void main(String[] args) {
        Square sq = new Square();
        System.out.println("Square root of 4: " + sq.mySqrt(4));
        System.out.println("Square root of 8: " + sq.mySqrt(8));
        System.out.println("Square root of 16: " + sq.mySqrt(16));
    }
}
