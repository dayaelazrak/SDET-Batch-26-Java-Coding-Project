package CodingProjectPart1;

public class AlphaCharacters {
    public static void main(String[] args) {

        String s1 = "Welcome123";
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (Character.isLetter(s1.charAt(i))){
                count++;
            }

        }
        System.out.println("Number of alpha characters present in s1 String: " + count);



    }
}
