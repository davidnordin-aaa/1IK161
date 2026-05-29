package Session7;
import java.util.*;

public class Task3 {
    public static String[] registerStudents(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int nrS = in.nextInt();
        in.nextLine();
        String[] course = new String[nrS];
        System.out.println("Enter students names: ");
        for (int s = 0; s < course.length; s++) {
            System.out.print((s + 1) + ". ");
            course[s] = in.next();
        }
        return course;
    }

    public static void main(String[] args) {
        System.out.println("Students enrolled in the course: ");

        for (String s: registerStudents()){
            System.out.println(s);
        }
    }
}
