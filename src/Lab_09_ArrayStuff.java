import java.util.Random;
import java.util.Scanner;

public class Lab_09_ArrayStuff {
    public static void main() {
        Random rnd = new Random();
        final int LENGTH = 100;
        int dataPoints[] = new int[LENGTH];
        int sum = 0;
        double average = 0.00;
        Scanner in = new Scanner(System.in);
        int inputNumber = 0;
        int tracker = 0;
        int trackerBreak = 0;
        int inputBreak = 0;
        int high = 0;
        int low = 100;
        boolean done = false;
        inputNumber = SafeInput.getRangedInt(in, "Enter your selected number 1-100", 1, 100);
        inputBreak = SafeInput.getRangedInt(in, "Again enter your selected number 1-100", 1, 100);

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }
        for (int dataPoint : dataPoints) {
            System.out.print(dataPoint + "|");
            sum = dataPoint + sum;
            if (dataPoint == inputNumber) {
                tracker++;}
            for (int i = 0; i < dataPoints.length; i++) {
                if (dataPoints[i] == inputBreak) {
                    done = true;
                    trackerBreak = i;
                    break;}
            }
            for (int i = 0; i < dataPoints.length; i++) {
                if (high < dataPoints[i])
                    high = dataPoint;}
            for (int i = 0; i < dataPoints.length; i++) {
                if (low > dataPoints[i])
                    low = dataPoint;}
        }
        average = (double) sum / LENGTH;
        System.out.println();
        System.out.println("Your total from the array is " + sum);
        System.out.println("Your average from the array is " + average);
        System.out.println("Your first number from the array came up " + tracker + " times");
        System.out.println("Your highest number from the array is " + high);
        System.out.println("Your lowest number from the array is " + low);


        if (done == true) {
            System.out.println("Your second number from the array came up at position " + trackerBreak);
        } else {
            System.out.println("Your second number did not come up");
        }


    }


}