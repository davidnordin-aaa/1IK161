package Assignment_1;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Input: Enter the amount of euros: ");
        int money = in.nextInt();
        System.out.println("Select the currency to convert to:");
        System.out.println("1 Swedish kronor");
        System.out.println("2 Norwegian kronor");
        System.out.println("3 Danish kronor");
        System.out.println("4 Exit");
        int option = in.nextInt();

        switch(option) {
            case 1:
                System.out.println(money + " euro is equal to " + (money * 11.32) + " SEK");
                break;
            case 2:
                System.out.println(money + " euro is equal to " + (money * 11.79) + " NOK");
                break;
            case 3:
                System.out.println(money + " euro is equal to " + (money * 7.46) + " DKK");
                break;
            case 4: break;
        }
    }
}
