package Nordin_assig2;
import java.util.*;

public class Task7 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Input: Enter the number of rows: ");
        int N = in.nextInt();
        System.out.print("Input: Enter the number of columns: ");
        int M = in.nextInt();
        int[][] A = new int [N][M]; //enter rows and column to create matrix

        int count = 1;
        for (int i = 0; i < N; i++) { //Enter elements in matrix
            for (int j = 0; j < M; j++) {
                System.out.print("Enter element " + count++ + " of " + (M * N) + ": ");
                A[i][j] = in.nextInt();
            }
        }

        System.out.println("\nThe matrix input:");
        for (int i = 0; i < A.length; i++) {
            System.out.println(Arrays.toString(A[i])); //print matrix A
        }

        System.out.println();
        int[][] B = new int[M][N];

        for (int i = 0; i < N; i++) { //add elements in matrix B
            for (int j = 0; j < M; j++) {
                B[j][N - 1 - i] = A[i][j];
            } // row in A is column in B, col filled in reverse order
        }

        System.out.println("Output: The entered matrix rotated by 90 degrees:"); //print matrix B
        for (int i = 0; i < B.length; i++) {
            System.out.println(Arrays.toString(B[i]));
        }
    }
}
