package ProblemSolving;

public class JosephusProblem {
    public static int josephus(int N, int k) {

        int i = 1, winner = 0;

        while (i <= N) {

            winner = (winner + k) % i;
            i++;
        }

        return winner + 1;
    }



    public static void main (String[] args) {

        int N = 7, k = 3;
        int ans = josephus(N, k);
        System.out.println(ans);
    }
}
