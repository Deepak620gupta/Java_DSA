
// if,else condition
// take input print adult or not adult
/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int age = sc.nextInt();
        if (age>18){
            System.out.println("Adult");

        }else {
            System.out.println("Not Adult");
        }
    }
}
*/

// take input print even ar odd

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x % 2 == 0) {
            System.out.println("Even");
        } else {

            System.out.println("Odd");
        }
    }
}*/

// take 2 input and print equal greater smaller

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a == b) {
            System.out.println("Equal");
        } else {
            if (a > b) {
                System.out.println("A is greater");
            } else {
                System.out.println("A is smaller");
            }
        }
    }

}*/


//  else if condition
/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a == b) {
            System.out.println("Equal");
        } else if (a > b) {

            System.out.println("A is greater");
        } else {
            System.out.println("A is smaller");
        }
    }
}*/

// print press button then hello namaste $ bonjour

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();

        if (button== 1) {
            System.out.println("Hello");
        } else if (button==2){

                System.out.println("namaste");
            } else if (button==3){
                System.out.println("bonjour");
            }else {
            System.out.println("invalid button");
        }
    }

}*/

// Switch Condition

package JAVA_DSA;

import java.util.Scanner;

public class Lecture_3_Condition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();

        switch (button) {
            case 1:
                System.out.println("Hello");
                break;

            case 2:
                System.out.println("Namaste");
                break;

            case 3:
                System.out.println("Bonjour");
                break;

            default:
                System.out.println("Invalid button");
        }


    }
}