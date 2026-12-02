package Arrays;
import java.util.*;
public class DuplicateInUnsorted {
    public static void main(String[] args){
        int[] arr={4,2,5,2,3,4,7,4};
        Set<Integer> set=new LinkedHashSet<>();

        for(int i:arr) set.add(i);

        System.out.println(set);
    }
}
