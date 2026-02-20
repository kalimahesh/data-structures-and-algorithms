package ProblemSolving;

public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Step 1: store prefix products
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Step 2: multiply suffix products in reverse
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4};
        ProductExceptSelf exceptSelf = new ProductExceptSelf();
      int[] out =  exceptSelf.productExceptSelf(input);

      for(int k : out){
          System.out.println(k);
      }

    }
}
