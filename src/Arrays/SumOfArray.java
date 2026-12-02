package Arrays;

public class SumOfArray {
    public static void main() {
        int[] array = {4, 9, 5, 8, 2, 9};
        int length = array.length;
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum = sum + array[i];

        }

        System.out.print("sum of element of array:" + sum);
    }
}
