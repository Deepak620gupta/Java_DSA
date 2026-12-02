package Arrays;

public class Largest {
    static void main() {
        int[]arr={2,10,15,833,88};
        /*Arrays.sort(arr);
        System.out.println("largest =" +arr[arr.length-1]);*/

        // 2nd method
        int large = arr[0];
        for (int i=1;i<arr.length;i++){
            if (arr[i]>large)
                large=arr[i];
        }
        System.out.println("Largest = "+large);
    }
}
