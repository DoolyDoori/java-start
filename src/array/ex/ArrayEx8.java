package array.ex;

import java.util.Scanner;

public class ArrayEx8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int studentCount = scanner.nextInt();

        System.out.print("Enter the number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        // Guard clause
        if (studentCount <= 0 || subjectCount <= 0) {
            System.out.println("Student and subject counts nust be positive");
            return;
        }

        int[][] scores = new int[studentCount][subjectCount];


        String[] subjects = new String[subjectCount];

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter the subject's name: ");
            subjects[i] = scanner.nextLine();
        }
        System.out.println();

        for (int i = 0; i < studentCount; i++) {
            System.out.println("[Enter student " + (i + 1) + "'s scores]");
            for (int j = 0; j < subjects.length; j++) {
                System.out.print(subjects[j] + " score: ");
                scores[i][j] = scanner.nextInt();
            }
            System.out.println();
        }

        for (int i = 0; i < studentCount; i++) {
            int total = 0;

            for (int j = 0; j < subjectCount; j++) {
                total += scores[i][j];
            }
            double average = (double) total / subjectCount;
            System.out.println("Student " + (i + 1) + "'s total score: " + total + ", average: " + average);
        }
    }
}
