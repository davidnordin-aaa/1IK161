package Nordin_assig2;
import java.util.*;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Input: Enter 10 people’s age: ");
        String ages = in.nextLine();

        ages = ages.replaceAll(" ", ""); //removes whitespaces
        String[] age = ages.split(","); //array by commas

        int[] compare = new int[age.length]; // copies into new int array
        for (int i = 0; i < age.length; i++) {
            compare[i] = Integer.parseInt(age[i]);
        }

        int first = 0, second = 0, third = 0;
        for (int i = 0; i < compare.length; i++) { //increases counters by age
            if (compare[i] < 18 ){
                first++;
            }
            else if (compare[i] >= 18 && compare[i] <= 65){
                second++;
            }
            else if (compare[i] > 65) {
                third++;
            }
        }

        System.out.println("Output:");
        System.out.println("1. <18: " + first + " people");
        System.out.println("2. 18-65: " + second + " people");
        System.out.println("3. >65: " + third + " people");
    }
}
