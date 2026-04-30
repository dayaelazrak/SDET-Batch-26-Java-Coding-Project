package CodingProjectPart1;

public class SwapTwoStrings {
    public static void main(String[] args) {
        String s1 = "Learning";
        String s2 = "Java";

        System.out.println("String1= " + s1);
        System.out.println("String2= " + s2);

        s1 = s1 + s2; //LearningJava
        s2 = s1.substring(0, s1.length() - s2.length());
        s1 = s1.substring(s2.length());
        System.out.println("String1= " + s1);
        System.out.println("String2= " + s2);
    }
}
