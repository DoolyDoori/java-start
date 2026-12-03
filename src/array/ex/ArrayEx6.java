package array.ex;

import java.util.Scanner;

public class ArrayEx6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = scanner.nextInt();

        // Guard clause
        if (size <= 0) {
            System.out.println("Array size must be positive");
            return;
        }

        int[] numbers = new int[size];


        System.out.println("Enter " + size + " numbers");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }


        int minNumber = numbers[0];
        int maxNumber = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < minNumber) {
                minNumber = numbers[i];
            } else if (numbers[i] > maxNumber) {
                maxNumber = numbers[i];
            }
        }

        System.out.println("minNumber = " + minNumber);
        System.out.println("maxNumber = " + maxNumber);

    }
}
