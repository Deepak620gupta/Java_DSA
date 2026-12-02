package Strings;

public class CountVCS {
    public static void main(String[] args) {
        String str = "Java is not easy";
        int v = 0, c = 0, s = 0;

        for (char ch : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) >= 0) v++;
            else if (ch == ' ') s++;
            else if (ch >= 'a' && ch <= 'z') c++;
        }

        System.out.println("Vowels=" + v + " Consonants=" + c + " Spaces=" + s);
    }
}