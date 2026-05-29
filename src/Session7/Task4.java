package Session7;
import java.util.*;

public class Task4 {

    public static void readScore(char[][] score){
        Scanner in = new Scanner(System.in);
        for (int st = 0; st < score.length; st++) {
            System.out.println("Student " + (st + 1) + ": ");
            for (int lab = 0; lab < score[0].length; lab++) {
                System.out.print("Lab" + (lab + 1) + ": ");
                score[st][lab] = in.next().charAt(0);
            }
        }
    }

    public static void printResults(char[][] score){
        for (int st = 0; st < score.length; st++){
            int pass = 0, fails = 0;
            for (int l = 0; l < score[0].length; l++){
                if (score[st][l] == 'p' || score[st][l] == 'P')
                    pass++;
                else
                    fails++;
            }
            System.out.println("Student " + (st + 1) + " passed " + pass + " labs");
        }
    }

    public static void main(String[] args) {
        char[][] results = new char[5][2];
        readScore(results);
        printResults(results);
    }
}
