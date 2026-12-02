
// for integer value
/*package Test;
import java.util.*;
public class AddElement {
    public static void main(String[] args){
        int[] arr={1,2,3};
        int x=4;

        int[] newArr=Arrays.copyOf(arr,arr.length+1);
        newArr[arr.length]=x;

        System.out.println(Arrays.toString(newArr));
    }
}*/

// for string value
package Arrays;

import java.util.*;

public class AddElement {
    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "papaya"};
        String x = "grapes";

        String[] newArr = Arrays.copyOf(arr, arr.length + 1);
        newArr[arr.length] = x;

        System.out.println(Arrays.toString(newArr));
    }
}