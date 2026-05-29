package Session5;

public class Task4 {
    public static void oddEven(int number){
        if (number % 2 == 0){
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }
    }

    public static String oddEvenNumber(int number){
        return ((number % 2 == 0)) ? "Even number" : "Odd number"; //Ternary operator
    }

    public static void main(String[] args) {
        oddEven(5);

        System.out.println(oddEvenNumber(8));
    }
}
