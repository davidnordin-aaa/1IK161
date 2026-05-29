package Nordin_assig2;
import java.util.*;

public class Task6 {
    public static void main(String[] args){
        System.out.print("Input: Enter the array: ");
        Scanner in = new Scanner(System.in);
        String num = in.nextLine();

        num = num.replaceAll(" ", "");
        String[] A = num.split(",");
        String[][] B = new String[A.length][A.length];

        for(int i = 0; i < B.length; i++){ //first row copied from A
            B[0][i] = A[i];
        }

        for (int i = 1; i < B.length; i++){ //consecutive rows after first
            for (int j = 0; j < B.length; j++){
                B[i][j] = B[i - 1][(j + 1) % B[i].length]; //change position to left, modulo if it gets out of index
            }
        }

        System.out.println("\nOutput: The square matrix created is:");
        for (int i = 0; i < B.length; i++){
            System.out.println(Arrays.toString(B[i])); //prints matrix
        }
    }
}
