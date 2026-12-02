package array;

public class ArrayDi0 {
    public static void main(String[] args) {
        //Make 2x3 scale array dimension

        int [][] arr = new int [2][3]; // 행(row), 열(column)

        arr[0][0] = 1; // row 0 , column 0
        arr[0][1] = 2; // row 0 , column 1
        arr[0][2] = 3; // row 0, column 2
        arr[1][0] = 4; // row 1, column 0
        arr[1][1] = 5; // row 1, column 1
        arr[1][2] = 6; // row 1 , column 2

        //Print first column
        System.out.print(arr[0][0] + " "); // column 1
        System.out.print(arr[0][1] + " "); // column 2
        System.out.print(arr[0][2] + " "); // column 3
        System.out.println(" "); //Move to the next line


        //Print second column
        System.out.print(arr[1][0] + " "); // column 1
        System.out.print(arr[1][1] + " "); // column 2
        System.out.print(arr[1][2] + " "); // column 3
    }

}
