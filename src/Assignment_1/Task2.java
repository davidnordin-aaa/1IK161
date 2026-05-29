package Assignment_1;

import java.util.Random;

public class Task2 {
    public static void main(String[] args){
        Random rand = new Random();
        int num1, num2, num3, num4, num5, num6, min, max; //generates 6 random integers (positive or negative)

        if (rand.nextBoolean()){
            num1 = rand.nextInt(-999,-100);
        }
        else{
            num1 = rand.nextInt(100,999);
        }
        if (rand.nextBoolean()){
            num2 = rand.nextInt(-999,-100);
        }
        else{
            num2 = rand.nextInt(100,999);
        }
        if (rand.nextBoolean()){
            num3 = rand.nextInt(-999,-100);
        }
        else{
            num3 = rand.nextInt(100,999);
        }
        if (rand.nextBoolean()){
            num4 = rand.nextInt(-999,-100);
        }
        else{
            num4 = rand.nextInt(100,999);
        }
        if (rand.nextBoolean()){
            num5 = rand.nextInt(-999,-100);
        }
        else{
            num5 = rand.nextInt(100,999);
        }
        if (rand.nextBoolean()){
            num6 = rand.nextInt(-999,-100);
        }
        else{
            num6 = rand.nextInt(100,999);
        }

        System.out.println("Input: The generated numbers are: " + num1 + " " + num2 + " " + num3 + " " + num4 + " " + num5 + " " + num6);

        max = Math.max(num1, Math.max(num2, Math.max(num3, Math.max(num4, Math.max(num5, num6)))));
        min = Math.min(num1, Math.min(num2, Math.min(num3, Math.min(num4, Math.min(num5, num6)))));

        int middle1 = Math.abs((max % 100) / 10);
        int middle2 = Math.abs((min % 100) / 10);

        System.out.print("Output: The maximum number is " + max + " and the minimum is " + min + ". ");
        System.out.print("The sum of middle digits of max and min is: " + (middle1 + middle2));
    }
}
