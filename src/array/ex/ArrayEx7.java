package array.ex;

import java.util.Scanner;

public class ArrayEx7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] scores = new int[4][3];
        String[] subjects = {"Korean", "English", "Math"};

        for (int i = 0; i < 4; i++) {
            System.out.println("Enter student " + (i + 1) + "'s scores");
            for (int j = 0; j < 3; j++) {
                System.out.print(subjects[j] + "  score: ");
                scores[i][j] = scanner.nextInt();


            }
            System.out.println();
        }

        for (int i = 0; i < 4; i++) {
            int total = 0;
            for (int j = 0; j < 3; j++) {
                total += scores[i][j];
            }
            double average = total / 3.0;
            System.out.println("Student " + (i + 1) + "'s total score:" + total + " average: " + average);
        }
    }
}
