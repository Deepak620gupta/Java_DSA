
// For Loop
/*package JAVA_DSA;

public class Lecture_4_Loops {
   public static  void main(String[] args) {

       for (int counter = 0; counter<100; counter=counter+1){
           System.out.println("Hello World");
       }

    }
}*/
/*package JAVA_DSA;

public class Lecture_4_Loops {
    public static void main(String[] args) {

        for (int counter = 0; counter <11; counter++) {
            System.out.println(counter);
        }

    }
}*/

// While Loop
/*package JAVA_DSA;

public class Lecture_4_Loops {
    public static void main(String[] args) {

       int i =0;
       while (i<11){
           System.out.println(i);
           i =i+1;
       }

    }
}*/

//do-while Loop
/*package JAVA_DSA;

public class Lecture_4_Loops {
    public static  void main(String[] args) {

      int i =0;
      do {
          System.out.println(i);
          i=i+1;
      }while (i<11);

        }

    }*/

//print the sum of first natural number

/*package JAVA_DSA;

import java.util.Scanner;

public class Lecture_4_Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
         int sum = 0;
         for (int i=0; i<=n;i++){
             sum=sum+i;
         }
         System.out.println(sum);
    }
}*/

// print the table a number input by user
package JAVA_DSA;

import java.util.Scanner;

public class Lecture_4_Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=1; i<11; i++){
            System.out.println(i*n);
        }
    }
}
