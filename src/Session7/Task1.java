package Session7;
import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        int[] array = new int[5];
        String[] courses = {"Java", "Data Structure", "Database"};
        int[] scores = new int[5];

        Scanner in = new Scanner(System.in);
        for (int i = 0; i < scores.length; i++){
            System.out.print("Enter score: ");
            scores[0] = in.nextInt();
        }

        System.out.println("Courses are: ");
        for (String c : courses){
            System.out.println(c);
        }
    }
}
