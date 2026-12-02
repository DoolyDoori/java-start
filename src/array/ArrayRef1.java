package array;

public class ArrayRef1 {
    public static void main(String[] args) {
        int [] students; // Declare the array variables
        students = new int[5]; // Crate an array

        // assign a value to an array elements
        students[0] = 90;
        students[1] = 80;
        students[2] = 70;
        students[3] = 60;
        students[4] = 50;

        System.out.println("Score of student1 = " + students[0]);
        System.out.println("Score of student2 = " + students[1]);
        System.out.println("Score of student3 = " + students[2]);
        System.out.println("Score of student4 = " + students[3]);
        System.out.println("Score of student5 = " + students[4]);

    }
}
