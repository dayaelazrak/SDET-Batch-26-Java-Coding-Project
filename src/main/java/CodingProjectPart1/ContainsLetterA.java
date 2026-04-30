package CodingProjectPart1;

import java.util.ArrayList;

public class ContainsLetterA {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("John");
        list.add("Anna");
        list.add("Pierre");
        list.add("Sam");
        list.add("Abby");
        list.add("Lilly");
        list.add("Ariel");

        for (int i = list.size()-1; i >=0; i--) {
            if(!list.get(i).toLowerCase().startsWith("a")){
                list.remove(i);
            }else {
                list.set(i, list.get(i).toLowerCase());
            }


        }System.out.println(list);
    }
}
