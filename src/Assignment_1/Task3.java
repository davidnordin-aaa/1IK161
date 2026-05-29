package Assignment_1;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Input: Enter a positive integer: ");
        int num = input.nextInt();
        if (num < 0){
            System.out.println("Wrong input, enter a positive integer");
        }
        else{
            String len = Integer.toString(num);
            System.out.println( "Output: The number of digits is: " + len.length());
        }
    }
}
