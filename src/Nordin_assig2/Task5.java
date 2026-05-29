package Nordin_assig2;
import java.util.*;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the array's element: ");
        String input = in.nextLine();

        input = input.replaceAll(" ", "");
        String[] list = input.split(","); //creates string array from input

        int[] elements = new int[list.length];

        for (int i = 0; i < list.length; i++){
            elements[i] = Integer.parseInt(list[i]); //copies string array into int array
        }

        System.out.println("Output: Increasing subarrays are:");
        for (int i = 0; i < elements.length - 1; i++){ //starts to print subarray
            if (elements[i] < elements[i + 1] ){
                System.out.print(elements[i]);

                while (i < elements.length - 1 && elements[i] < elements[i + 1]){ //continues to print subarray
                    System.out.print(", " + elements[i + 1]);
                    i++;
                }
                System.out.println();
            }
            }
        }
        }
