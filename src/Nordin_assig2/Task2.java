package Nordin_assig2;
import java.util.Scanner;

public class Task2 {
    public static boolean validateNum(String value) {
        if (value.length() != 13) { //checks length of input
            return false;
        }

        String first = value.substring(0, 8);
        for (int i = 0; i < first.length(); i++) { //checks first 8 digits
            char num = first.charAt(i);
            if (!Character.isDigit(num)) {
                return false;
            }
        }

        if (value.charAt(8) != '-') //checks for '-'
            return false;

        String second = value.substring(9, 12); //checks last 4 digits
        for (int i = 0; i < second.length(); i++) {
            char num = second.charAt(i);
            if (!Character.isDigit(num)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String value = "";
        while(!value.equals("exit")){
            Scanner in = new Scanner(System.in);
            System.out.print("Enter a personal number: ");
            value = in.nextLine();

            if(validateNum(value)) { //if input is true
                System.out.println("Personal identity number is correct.");
                System.out.print("Enter \"continue\" to continue and \"exit\" to quit: ");
                value = in.nextLine();
                System.out.println();
            } else { // if input is false
                System.out.println("Invalid personal identity number.");
                System.out.print("Enter \"continue\" to continue and \"exit\" to quit: ");
                value = in.nextLine();
                System.out.println();
                }
            }
        }
    }
