package notes;

public class Task2 {
    public static void main(String[] args){
        int result = divideNumbers(10,0);
        System.out.println(result);
    }

    public static int divideNumbers(int a, int b){
        if (b == 0)
            return 0;
        else return a/b;
    }
}
