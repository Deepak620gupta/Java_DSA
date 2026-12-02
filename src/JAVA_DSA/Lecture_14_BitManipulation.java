package JAVA_DSA;

/*public class Lecture_14_BitManipulation {
    public static void main(String[] args){
// Get bit operation
        int n=5;
        int pos=2;
        int bitMask =1<<pos;
        if ((bitMask&n)==0){
            System.out.println("bit was zero");
        }else {
            System.out.println("bit was one");
        }
    }
}*/


/*public class Lecture_14_BitManipulation {
    public static void main(String[] args) {
// Set bit operation
        int n = 5;
        int pos = 1;
        int bitMask = 1 << pos;
        int newNumber=bitMask|n;
        System.out.println(newNumber);
    }
}*/

/*public class Lecture_14_BitManipulation {
    public static void main(String[] args) {
// Get clear operation
        int n = 5;
        int pos = 2;
        int bitMask = 1 << pos;
        int notBitMask= ~(bitMask);
        int newNumber=notBitMask & n;
        System.out.println(newNumber);
    }
}*/

import java.util.Scanner;

public class Lecture_14_BitManipulation {
    public static void main(String[] args) {
// update bit operation
        Scanner sc = new Scanner(System.in);
        int oper=sc.nextInt();
        //oper=1; set oper=0:clear
        int n = 5;
        int pos = 1;
        int bitMask = 1<<pos;
        if (oper==1){
            //set
            int newNumber=bitMask|n;
            System.out.println(newNumber);
        }else {
            //clear
            int newBitMask= ~(bitMask);
            int newNumber=newBitMask&n;
            System.out.println(newNumber);
        }
    }
}
