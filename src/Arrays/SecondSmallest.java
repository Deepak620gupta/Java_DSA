package Arrays;

public class SecondSmallest {

    static void main() {
        int arr[] = {13, 18, 33, 22, 0};
        /*Arrays.sort(arr);
        System.out.println("Second Smallest ="+arr[1]);*/

        // second method

        int min = Integer.MAX_VALUE;
        int s_min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                s_min = min;
                min = arr[i];
            } else if (arr[i] < s_min)
                s_min = arr[i];
        }
        System.out.println("Second Smallest=" + s_min);
    }
}
