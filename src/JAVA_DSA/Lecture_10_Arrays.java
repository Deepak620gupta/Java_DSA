/*package JAVA_DSA;

import java.util.*;
public class Lecture_10_Arrays {
    public static void  main(String[] args){
        int[]marks=new int[3];
        marks[0]=88;
        marks[1]=98;
        marks[2]=92;
       // System.out.println(marks[0]);
      //  System.out.println(marks[1]);
      //  System.out.println(marks[2]);

        for (int i=0; i<3;i++){
            System.out.println(marks[i]);
        }

    }
}*/

// take input the print arrays

/*package JAVA_DSA;

import java.util.*;

public class Lecture_10_Arrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        // input
        int numbers[] = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // output
        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);
        }

    }
}*/


// ques- take an array as input from user Serach for a gove number X and print the index at which it occurs
package JAVA_DSA;

import java.util.*;

public class Lecture_10_Arrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];
        // input

        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }
        int x = sc.nextInt();

        //output
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                System.out.println("x found at index:" + i);
            }


        }
    }
}