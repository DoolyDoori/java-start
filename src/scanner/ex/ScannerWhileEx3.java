package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int count = 0;
        int input = 0;


        System.out.println("Enter the number (type -1 to quit): ");
        while (true) {
            input = scanner.nextInt();

            if (input == -1) {
                break;
            }
            sum += input;
            count++;

        }
        if (count == 0) {
            System.out.println("No numbers were entered.");
            return;

        }

        //short version

        /* while ((input = scanner.nextInt()) != -1) {
            sum += input;
            count++; } */

        double average = (double) sum / count;
        System.out.println("sum = " + sum);
        System.out.println("average = " + average);
    }
}

