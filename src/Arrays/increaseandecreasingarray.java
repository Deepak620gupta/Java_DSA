package Arrays;

import java.util.*;

public class increaseandecreasingarray {

    public static void main(String[] args) {
        int arr[] = {83, 7, 1, 6, 59, 9};

        Arrays.sort(arr);

        int n = arr.length;

        for (int i = 0; i < n / 2; i++)
            System.out.print(arr[i] + " ");

        for (int i = n - 1; i >= n / 2; i--)
            System.out.print(arr[i] + " ");
    }
}