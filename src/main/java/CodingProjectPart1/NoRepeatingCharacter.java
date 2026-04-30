package CodingProjectPart1;

public class NoRepeatingCharacter {
    public static void main(String[] args) {
        String s = "abracadabra";
        for (int i = 0; i < s.length(); i++) {
            char ch =   s.charAt(i);
            if (s.indexOf(ch)==s.lastIndexOf(ch)){
                System.out.println("The First Non-Repeating Character is: " + ch + ".");            break;

            }
        }}
}
