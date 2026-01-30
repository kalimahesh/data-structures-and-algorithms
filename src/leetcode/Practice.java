package leetcode;

import java.util.Arrays;

public class Practice {
    static int getCount(int[] num) {
        int j = 1;
        for (int i = 1; i < num.length; i++) {
            if (num[i - 1] != num[i]) {
                num[i - 1] = num[i];
                j++;
            }

        }



        return j;
    }

    public static void main(String[] args) {
        int[] num = {1, 1, 2, 2, 3, 3, 4};
        int var =getCount(num);
        System.out.println(var);

    }
}
