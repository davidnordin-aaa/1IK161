package notes;

public class Task5 {
    public static void main(String[] args) {
        double[] mylist = new double[10];
        callisto(mylist);
        europa(mylist);
    }
    public static void europa(double[] x) {
        int y = 0;
        while (y < x.length) {
            System.out.println(x[y]);
            y++;
        }
    }
    public static void callisto(double[] x) {
        for (int i = 0; i < 10; i++) {
            double r = (i + 10) / 2;
            x[i] = r;
        }

    }
}
