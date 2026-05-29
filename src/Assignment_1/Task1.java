package Assignment_1;
import java.util.Random;


public class Task1 {
    public static void main (String[] args){
        Random rand = new Random();
        int sum = 0;
        int num1 = rand.nextInt( 100, 999); //generate 10 random integers, then print them out
        int num2 = rand.nextInt( 100, 999);
        int num3 = rand.nextInt( 100, 999);
        int num4 = rand.nextInt( 100, 999);
        int num5 = rand.nextInt( 100, 999);
        int num6 = rand.nextInt( 100, 999);
        int num7 = rand.nextInt( 100, 999);
        int num8 = rand.nextInt( 100, 999);
        int num9 = rand.nextInt( 100, 999);
        int num10 = rand.nextInt( 100, 999);

        System.out.println("Input: The generated numbers are: " + num1 + ", " + num2 + ", " + num3 + ", " + num4 + ", " + num5 +
                ", " + num6 + ", " + num7 + ", " + num8 + ", " + num9 + ", " + num10);

        int random1 = (num1 % 100) / 10; //separates the middle digit
        int random2 = (num2 % 100) / 10;
        int random3 = (num3 % 100) / 10;
        int random4 = (num4 % 100) / 10;
        int random5 = (num5 % 100) / 10;
        int random6 = (num6 % 100) / 10;
        int random7 = (num7 % 100) / 10;
        int random8 = (num8 % 100) / 10;
        int random9 = (num9 % 100) / 10;
        int random10 = (num10 % 100) / 10;

        if (random1 % 2 == 0){
            sum += random1;
        }
        if (random2 % 2 == 0){
            sum += random2;
        }
        if (random3 % 2 == 0){
            sum += random3;
        }
        if (random4 % 2 == 0){
            sum += random4;
        }
        if (random5 % 2 == 0){
            sum += random5;
        }
        if (random6 % 2 == 0){
            sum += random6;
        }
        if (random7 % 2 == 0){
            sum += random7;
        }
        if (random8 % 2 == 0){
            sum += random8;
        }
        if (random9 % 2 == 0){
            sum += random9;
        }
        if (random10 % 2 == 0){
            sum += random10;
        }
        System.out.println("Output: The sum of middle digits is: " + sum);
    }
}