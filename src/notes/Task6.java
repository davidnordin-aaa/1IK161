package notes;

public class Task6 {
    public static void main(String[] args) {
        int[] array = {0, 1, 2, 3, 4,};
        int key = 3;
        int pos;
        for (pos = 0; pos < array.length; pos++) {
            if (array[pos] == key) {
                break;
            }
        }
        System.out.println("found " + key + " at " + pos);

        System.out.println();

        int newarray[][] = {{4,3}, {2,1}};
        int i,j;
        for (i = 1; i > -1; i--) {
            for (j = 1; j > -1; j--) {
                System.out.println(newarray[i][j]);
            }
        }
    }
}
