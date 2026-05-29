package notes;

public class Task1 {
    public static void main(String[] args) {
        for (int it = 6; it > 0; it = it - 2){
            System.out.println(it);
        }

        System.out.println();

        int it = 6;
        do{
            System.out.println(it);
            it = it - 2;
        }while (it > 0);
    }
}
