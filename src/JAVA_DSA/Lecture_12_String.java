/*package JAVA_DSA;

public class Lecture_12_String {
    public static void  main(String[] args){

        String name = "Java";

        System.out.println("Length: " + name.length());
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Character at 1: " + name.charAt(1));
    }
}*/

// String Builder

/*package JAVA_DSA;

public class Lecture_12_String {
    public static void main(String[] args) {

       // StringBuilder sb = new StringBuilder("Tonny");

        StringBuilder sb = new StringBuilder("T");
        sb.append("o");
        sb.append("n");
        sb.append("n");
        sb.append("y");
        //sb.append("onny");
        System.out.println(sb);

        // add text from end

/*
        // char at index 0

        System.out.println(sb.charAt(0));

// set char at index 0

        sb.setCharAt(0, 'D');
        System.out.println(sb);

// insert char index 2
        sb.insert(2,'n');
        System.out.println(sb);

        // delete char
        sb.delete(2,3);
        System.out.println(sb);

    }
}*/


// Reverse string using StringBuilder

package JAVA_DSA;

public class Lecture_12_String {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello Ram");
        for (int i=0; i<sb.length()/2; i++){
            int front =i;
            int back =sb.length()-1-i;
            char frontChar= sb.charAt(front);
            char backChar=sb.charAt(back);
             sb.setCharAt(front,backChar);
             sb.setCharAt(back,frontChar);
        }
        System.out.println(sb);
    }
}