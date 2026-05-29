package Session6;

public class Task2 {

    public static String formatNumber(int value){
        return String.format("%020d", value);
    }

    /*
    public static void formatN(int value){
        System.out.printf("%14d", value);
    }
    */

    public static String formatNumber(double value){
        return String.format("%20.2f", value);
    }

    public static String formatNumber(String value){
        return String.format("%.3f", Double.parseDouble(value));
    }

    public static void main(String[] args){
        System.out.println(formatNumber(20));
        System.out.println();
        //formatN(456);
        System.out.println(formatNumber(24.512421));
        System.out.println();
        System.out.println(formatNumber(234));
    }
}
