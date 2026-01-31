package DSACourse;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class JosephusProblem {
    public int josephus(int n, int k) {
        // code here
        Queue<String> queue = new LinkedList<>();
        Stack stack = new Stack<>();
        String
        int res = 0;

        //  1 2 3 4 5 , k = 1
        for (int i = 2; i <= n; i++) {
            res = (res + k) % i;
        }

        return res + 1;

    }
    public static void main(String[] args) {
        JosephusProblem problem = new JosephusProblem();
       int win =  problem.josephus(5,2);
        System.out.println(win);
    }
}
