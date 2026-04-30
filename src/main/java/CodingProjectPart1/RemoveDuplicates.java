package CodingProjectPart1;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(10);
        list.add(20);
        list.add(20);
        list.add(30);
        list.add(30);
        Set<Integer> set = new LinkedHashSet<>(list);
        list = new ArrayList<>(set);
        System.out.println(list);






    }
}
