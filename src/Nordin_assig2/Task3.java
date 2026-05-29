package Nordin_assig2;
import java.util.*;

public class Task3 {
    public static void netSalary(double salary) {
        String formatSalary = String.format(Locale.US, "%.2f", salary); //formats to 2 decimals and dot instead of comma
        System.out.println("Gross salary: " + formatSalary + " kSEK");

        double church = salary * 0.0022; // calculates church tax then prints out
        String formatChurch = String.format(Locale.US,"%.2f", church);
        System.out.println("Church fee: " + formatChurch + " kSEK");

        double tax; // calculate income tax
        if (salary <= 200) { // salary less than 200
            tax = salary * 0.2;
        } else if (salary <= 468) { //less than 468
            tax = 200 * 0.2 + (salary - 200) * 0.3212;
        } else if (salary <= 675) { // less than 675
            tax = 200 * 0.2 + (468 - 200) * 0.3212 + (salary - 468) * 0.5235;
        }
        else{ //greater than 675
            tax = 200 * 0.2 + (468 - 200) * 0.3212 + (675 - 468) * 0.5235 + (salary - 675) * 0.5748;
        }

        String formatTax = String.format(Locale.US, "%.2f", tax);
        System.out.println("Tax: " + formatTax + " kSEK"); //prints income tax

        String formatNetSalary = String.format(Locale.US,"%.2f", (salary - church - tax)); //Calculates and prints total tax
        System.out.println("Net salary: " + formatNetSalary + " kSEK");
    }

    public static void readSalary(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a salary: ");
        double salary = in.nextDouble();
        netSalary(salary);
    }

    public static void main(String[] args) {
        readSalary();
    }
}
