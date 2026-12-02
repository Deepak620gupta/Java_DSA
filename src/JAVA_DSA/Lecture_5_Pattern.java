/*package JAVA_DSA;// print solid rectangle

public class Lecture_5_Pattern {
    public static void main(String[] args){
        int n= 4;
        int m=5;
        for (int i =1; i<=n; i++){  //outer loop
            for (int j=1 ;j<=m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/


// print hallow rectangle


/*package JAVA_DSA;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        int n = 4;
        int m = 5;
        for (int i = 1; i<=n; i++){
            for (int j =1; j<=m; j++){
                if (i==1 || j==1 || i==n || j==m){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}*/



/*package JAVA_DSA;// print solid rectangle

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        int n = 4;
        for (int i=1; i<=n;i++){
            for (int j= 1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
*/


// print Inverted pyramid
/*package JAVA_DSA;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        int n = 4;
        for (int i=n; i>=1;i--){
            for (int j= 1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

// print pattern (inverted half pyramid rotated by 180)


/*package JAVA_DSA;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

/*package JAVA_DSA;
// print pattern (inverted half pyramid rotated by 180)(input by user)

import java.util.Scanner;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

// print pattern(Half pyramid with number)

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i=1; i<=n; i++){
            for (int j=1;j<=i; j++){
                System.out.print(j+ " ");
            }
            System.out.println();
        }
    }
}*/

// print pattern(inverted half pyramid with numbers)

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
         for (int i=1; i<=n; i++){
             for (int j= 1; j<=n-i+1; j++){
                 System.out.print(j);
             }
             System.out.println();
         }

    }
}*/

// print pattern (floyd's triangle number)
/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int number = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
    }
}*/


// print pattern(0-1 Triangle)
package JAVA_DSA;

import java.util.Scanner;

public class Lecture_5_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                int sum = i + j;
                if (sum % 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
