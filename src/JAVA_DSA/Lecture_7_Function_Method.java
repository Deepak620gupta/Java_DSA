/*package JAVA_DSA;
import java.util.*;


public class Lecture_7_Function_Method {
    public static void printMyName(String name){
        System.out.println(name);
        return;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name= sc.next();
        printMyName(name);
    }
}*/


// add two number and sum

/*package JAVA_DSA;
import java.util.*;


public class Lecture_7_Function_Method {
    public static int calculateSum(int a, int b){
        int sum =a+b;
        return sum;
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calculateSum(a,b);
        System.out.println(sum);
     }
}*/

// make a function to add 2 num and return product
/*package JAVA_DSA;
import java.util.*;


public class Lecture_7_Function_Method {
    public static int calculateProduct(int a, int b){
        int product =a*b;
        return product;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int product = calculateProduct(a,b);
        System.out.println(product);
    }
}*/

// find factorial

package  JAVA_DSA;
import java.util.*;


public class Lecture_7_Function_Method {

    public static void printFactorial(int n){
        if (n<0){
            System.out.println("Invalid Number");
            return;
        }
       int factorial = 1;
        for (int i =n; i>=1; i--){
            factorial=factorial*i;

        }
        System.out.println(factorial);
        return;
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
        printFactorial(n);
    }
}