package Assignment_1;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Input: Enter 5 integers that are separated by commas: ");
        String numbers = input.nextLine();

        int first = numbers.indexOf(","); // finds positions of the four commas in the input
        int second = numbers.indexOf(',', first + 1);
        int third = numbers.indexOf(',', second + 1);
        int fourth = numbers.indexOf(',', third + 1);

        String dupl1 = numbers.substring(0, first); //separate the input by commas
        String dupl2 = numbers.substring(first + 1, second);
        String dupl3 = numbers.substring(second + 1, third);
        String dupl4 = numbers.substring(third + 1, fourth);
        String dupl5 = numbers.substring(fourth + 1);

        if (dupl1.equals(dupl2)|| dupl1.equals(dupl3) || dupl1.equals(dupl4) || dupl1.equals(dupl5)){ //compares all dupl variables
            System.out.println("Output: DUPLICATES");
        }
        else if (dupl2.equals(dupl3) || dupl2.equals(dupl4) || dupl2.equals(dupl5)){
            System.out.println("Output: DUPLICATES");
        }
        else if (dupl3.equals(dupl4) || dupl3.equals(dupl5)){
            System.out.println("Output: DUPLICATES");
        }
        else if (dupl4.equals(dupl5)){
            System.out.println("Output: DUPLICATES");
        }
        else{
            System.out.println("Output: ALL UNIQUE");
        }
    }
}
