package Arrays;

public class AvreageOfArray {
    public static void main(String[] args) {
        int arr[] = {2, 5, 78, 98, 21};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];

        }
        float avg = sum / arr.length;
        System.out.print("Average of all element:" + avg);
    }
}
