
// find smallest element in Array
package Arrays;

import static java.util.Arrays.sort;


public class Array {
    static void main(String[] args) {
        int[] arr = {22, 5, 10, 51, 33};
       /* sort(arr);
        System.out.println("Smallest =" +arr[0]);*/


        // 2nd method
        int small = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < small)
                small = arr[i];
        }
        System.out.println("smallest =" + small);
    }
}
