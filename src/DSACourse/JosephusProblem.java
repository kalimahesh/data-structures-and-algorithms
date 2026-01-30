package DSACourse;

public class JosephusProblem {
    public int josephus(int n, int k) {
        // code here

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
