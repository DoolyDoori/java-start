package array;

public class ArrayDi3 {
    public static void main(String[] args) {
        //Initialize a 2x3 two-dimensional array

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6}
        };


        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                System.out.print(arr[row][column] + " ");

            }
            System.out.println();//Move to the next line
        }


    }

}
