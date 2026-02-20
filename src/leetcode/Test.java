package leetcode;

public class Test {
    public boolean isMatch(String s, String p) {
        int maxLength= Math.max(s.length(),p.length());

        for(int i =0;i<maxLength;i++){

            if(s.charAt(i)!= p.charAt(i)){

                char s1 = s.charAt(i);
                char p1 = p.charAt(i);

                if(p1 == '.'){
                    return s.length() > i+1 ? true : false;

                }else if(p1 == '*'){
                    return true;
                }else{
                    return false;
                }



            }





        }
        return false;

    }
    public static void main(String[] args) {
        Test test = new Test();
       boolean match =  test.isMatch("aab","c*a*b");
       System.out.println("Match result: " + match);
    }
}
