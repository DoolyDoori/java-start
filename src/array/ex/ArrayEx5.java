package array.ex;

import java.util.Scanner;

public class ArrayEx5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        int sum = 0;
        double average;

        System.out.println("Enter 5 numbers");
        for (int i = 0; i < 5; i++) {
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }
        average = (double) sum / 5;
        System.out.println("sum = " + sum);
        System.out.println("average = " + average);

    }
}
