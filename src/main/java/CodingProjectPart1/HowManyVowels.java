package CodingProjectPart1;

public class HowManyVowels {
    public static void main(String[] args) {

        String s1 = "documentation";
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'u'){
                count++;
            }

        }
        System.out.println("String, " + s1 + ", contains: " + count + ".");
    }
}

