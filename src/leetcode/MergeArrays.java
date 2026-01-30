package leetcode;

public class MergeArrays {
    public static void mergeArrays(int[] arr1, int[] arr2, int n1,
                                   int n2, int[] arr3) {

        int i = 0;
        int j = 0;
        int k = 0;
        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                arr3[k++] = arr1[i++];
            } else {
                arr3[k++] = arr2[j++];
            }

        }

        // Store remaining elements of first array
        while (i < n1)
            arr3[k++] = arr1[i++];

        // Store remaining elements of second array
        while (j < n2)
            arr3[k++] = arr2[j++];




    }


    public static void main(String[] args) {
        int[] firstArray = {1, 3};
        int k1 = firstArray.length;

        int[] sencondArray = {2, 4};
        int k2 = sencondArray.length;
        int[] outputArray = new int[k1 + k2];
        mergeArrays(firstArray, sencondArray, k1, k2, outputArray);

        System.out.println("Array after merging");
        for (int l = 0; l < k1 + k2; l++)
            System.out.print(outputArray[l] + " ");

    }


}


