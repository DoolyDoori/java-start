package array;

public class ArrayRef2 {
    public static void main(String[] args) {
        int [] students; // Declare an array variable
        students = new int[5]; // Create and initialize an array.

        // assign a value to an array elements
        students[0] = 90;
        students[1] = 80;
        students[2] = 70;
        students[3] = 60;
        students[4] = 50;

        for (int i = 0; i < students.length; i++) {
            System.out.println("Score of student" + (i + 1) + ": " + students[i]);

        }

    }
}
