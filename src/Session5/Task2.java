package Session5;

public class Task2 {

    public static void multiplicationTable(int number){
        for (int i = 1; i <= 10; i++){
            System.out.println(number + " * " + i + " = " + (number * i));
        }
    }

    public static void main(String[] args) {
        multiplicationTable(7);
        System.out.println();
        multiplicationTable(5);
    }
}
