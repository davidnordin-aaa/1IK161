package Session7;
import java.util.*;

public class Task2 {
    public static int sum(int num1, int num2) {
        return num1 + num2;
    }

    public static void readScores(int[] score){
        Scanner in = new Scanner(System.in);
        int i = 0;
        while (i < score.length){
            System.out.print("Enter score " + (i + 1 ) + ": ");
            score[i] = in.nextInt();
            i++;
        }
    }

    public static void printScores(int[] score){
        System.out.println("The scores achieved are:");
        for (int j = 0; j < score.length; j++){
            System.out.print(score[j] + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[5];
        readScores(arr);
        printScores(arr);
    }
}
