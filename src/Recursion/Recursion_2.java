
// print the number 1 to 5
package Recursion;

public class Recursion_2 {
    public static void printNumb(int n){
        if (n==6){
            return;
        }
        System.out.println(n);
        printNumb(n+1);
    }

    public static void main(String[] args){
        int n = 1;
        printNumb(n);
    }
}
