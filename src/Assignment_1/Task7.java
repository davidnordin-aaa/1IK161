package Assignment_1;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Input: Enter a string: ");
        String sentence = in.nextLine();
        int i = 0;
        int count = 0;
        do {
            char letter = sentence.charAt(i);
            letter = Character.toLowerCase(letter);
            if ("abcdefghijklmnopqrstuvwxyzåäö".indexOf(letter) != -1){ //if the letter never occurs, indexOf returns -1
                count++;
            }
            i++;
        } while (i < sentence.length());
        System.out.println("Output: Number of letters is: " + count);
    }
}
