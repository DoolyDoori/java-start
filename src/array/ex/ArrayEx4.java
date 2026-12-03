package array.ex;

import java.util.Scanner;

public class ArrayEx4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int count = scanner.nextInt();

        //Guard clause (prevent NaN, or SizeException)
        if (count <= 0){
            System.out.println("Array size must be positive.");
            return;
        }

        int[] numbers = new int[count];
        int sum = 0;

        System.out.println("Enter " + count + " numbers");
        for (int i = 0; i < count; i++) {
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }
        double average = (double) sum /count;
        System.out.println("Sum of the elements:" + sum);
        System.out.println("Average of the elements: " + average);


    }

}
