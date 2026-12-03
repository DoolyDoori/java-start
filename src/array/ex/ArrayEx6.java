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

        for (int number : numbers) {
            if (number < minNumber) {
                minNumber = number;
            } else if (number > maxNumber) {
                maxNumber = number;
            }
        }

        System.out.println("minNumber = " + minNumber);
        System.out.println("maxNumber = " + maxNumber);

    }
}
