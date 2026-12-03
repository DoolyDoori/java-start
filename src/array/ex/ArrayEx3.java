package array.ex;

import java.util.Scanner;

public class ArrayEx3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [] numbers = new int [5];

        System.out.println("Enter " + numbers.length + " numbers");
        for(int i =0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        System.out.println("Entered numbers in reverse");
        for (int i = (numbers.length - 1); i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i > 0) {
                System.out.print(", ");
            }

        }
    }
}
