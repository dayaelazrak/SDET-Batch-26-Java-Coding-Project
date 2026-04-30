package CodingProjectPart1;

import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        char[] letters1 = s1.toCharArray();
        Arrays.sort(letters1);
        char[] letters2 = s2.toCharArray();
        Arrays.sort(letters2);

        String s3 = new String(letters1);
        String s4 = new String(letters2);
        System.out.println(s3);
        System.out.println(s4);

        if (s3.equals(s4)){
            System.out.println("These two strings are Anagrams: " + s1 + " " + s2 );
        }else {
            System.out.println("They are not Anagrams");
        }


    }
}
