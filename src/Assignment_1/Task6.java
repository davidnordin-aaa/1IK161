package Assignment_1;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Input: Enter a sentence: ");
        String sentence = input.nextLine();
        String word = "";

        for (int i = 0; i < sentence.length(); i++){
            char letter = sentence.charAt(i); // first char of the sentence
            if (letter == ' '){
                if (!word.isEmpty()){ //checks if word contains something,
                    System.out.println(word);
                }
                word = "";
            }
            else{
                word += letter;
            }
        }
        if (!word.isEmpty()){ //prints last word since there are no spaces
            System.out.println(word);
        }
    }
}
