package array;

public class ArrayDi4 {
    public static void main(String[] args) {
        //Make NxM scale array dimension (change the number)

        int[][] arr = new int [3][2];

        int value = 1;

        // 내부
        for (int row = 0; row < arr.length; row ++) {
            for (int column = 0; column < arr[row].length; column++) {
                arr[row][column] = value++;
            }
        }

        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                System.out.print(arr[row][column] + " ");

            }
            System.out.println();//Move to the next line
        }


    }

}
