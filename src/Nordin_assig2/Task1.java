package Nordin_assig2;
import java.util.Scanner;
public class Task1 {

    public static String Capitalize(String sentence){
        String result = "";
        for (int i = 0; sentence.length() > i; i++){
            char letter = sentence.charAt(i);
            char cap = Character.toUpperCase(letter);
            result += cap;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Input: Enter a sentence: ");
        String sentence = in.nextLine();
        System.out.println("Output: " + Capitalize(sentence));
    }
}
