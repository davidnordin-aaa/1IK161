package notes;

public class Task4 {
    static boolean isPossible(int l, int m, int x, int y){
        if (l * m == x + y)
            return true;
            return false;
        }

    public static void main(String[] args) {
        int l = 3, m = 2, x = 4, y = 2;

        if (isPossible(l, m, x, y)) {
            System.out.println("Possible");
        }
        else {
            System.out.println("Not Possible");
        }
    }

}
