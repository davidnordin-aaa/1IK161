package Session6;
import java.util.*;

public class Task3 {
    public static void main(String[] args){
        int[] score = new int[5];
        score[4] = 56;
        score[0] = 34;
        score[3] = 78;

        String[] cars = {"Volvo", "Saab", "BMW", "Audi"};

        for (int i = 0; i < cars.length; i++) {
            System.out.println(cars[i]);
        }

        String[] courses = new String[3];
        Scanner in = new Scanner(System.in);
        int it = 0;

        while (it < courses.length) {
            System.out.print("Enter course " + (it + 1) + ": ");
            courses[it] = in.nextLine();
            it++;
        }

        System.out.println("\nThe list of courses:");
        for (String c: courses){
            System.out.println(c);
        }

        int n = cars.length;
        String[] vehicles = new String[n];
        for (int j = 0; j < n; j++){
            vehicles[j] = cars[j];
        }
        System.out.println("\nThe list of vehicles:");
        for (String v: vehicles){
            System.out.println(v);
        }

        String[] SwedenCars = new String[n];
        System.arraycopy(cars, 0, SwedenCars, 0, 2);
    }
}
