/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_11_2DArrays {
    public  static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] numbers = new int[rows][cols];

        // input
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                numbers[i][j] = sc.nextInt();
            }
        }

        // output
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}*/


// ques - TAke an  matrix as input from the user.
// Search for a given numbers X and print the indicates at which it occurs

package JAVA_DSA;

import java.util.Scanner;

public class Lecture_11_2DArrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] numbers = new int[rows][cols];

        // input
        // row
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        int x= sc.nextInt();
        for (int i = 0; i<rows; i++){
            for (int j=0;j<cols; j++){
                // compare with x

                if (numbers[i][j]==x){
                    System.out.println("x found at location(" + i +", "+ j + ")");
                }
            }
        }
    }
}