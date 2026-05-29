package Session6;
import java.util.Scanner;

public class Task1 {

    public static int countLetters(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++){
            //if (Character.isLetter(sentence.charAt(i)))
            if ((sentence.charAt(i) >= 'A' && sentence.charAt(i) <= 'Z') ||
                (sentence.charAt(i) >= 'a' && sentence.charAt(i) <= 'z'))
                count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = in.nextLine();
        System.out.println("\"" + sentence + "\"" + " contains " + countLetters(sentence) + " letters");


    }
}
