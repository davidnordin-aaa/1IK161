package Session5;
import java.util.Scanner;

public class Task1 {

    public static String displayMsg(){
        return "Welcome to a value-returning method in java";
    }

    public static String printMsg(String msg){
        return msg;
    }

    public static void msg(){
        System.out.println("Welcome to methods in Java");
    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        msg();

        System.out.println(displayMsg());

        System.out.print("Enter a string: ");
        String message = in.nextLine();

        System.out.println(printMsg(message));
    }
}
