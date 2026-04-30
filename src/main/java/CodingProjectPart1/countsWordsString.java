package CodingProjectPart1;

public class countsWordsString {
    public static void main(String[] args) {
        String howMany = "Java is fun";
        String [] words = howMany.split(" ");
        System.out.println("The input: " + howMany + " retrun: " + words.length);
    }
}
