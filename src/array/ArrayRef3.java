package array;

public class ArrayRef3 {
    public static void main(String[] args) {
        int [] students; // Declare an array variables
        students = new int[]{90, 80, 70, 60, 50};// Create and initialize an array


        for (int i = 0; i < students.length; i++) {
            System.out.println("Score of student" + (i + 1) + ": " + students[i]);

        }

    }
}
