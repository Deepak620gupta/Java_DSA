package Arrays;
import java.util.*;
public class RepeatingInArray {
    public static void main(String[] args){

        int[] arr={1,2,3,2,4,1};
        Set<Integer> set=new HashSet<>();
        Set<Integer> dup=new HashSet<>();

        for(int i:arr)
            if(!set.add(i)) dup.add(i);

        System.out.println(dup);

    }
}
