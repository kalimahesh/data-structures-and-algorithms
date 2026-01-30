package DSACourse;

public class ReverseInteger {
    int rev = 0;

    public int reverse(int i) {

        while (i!=0){
            int last = i % 10;
            rev = rev * 10 + last;
            i = i/10;
        }
        return rev;
    }

    public static void main(String[] args) {
        ReverseInteger reverseInteger = new ReverseInteger();
        System.out.println(reverseInteger.reverse(123));
        
    }

}
