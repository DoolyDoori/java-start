package array;

public class EnhancedFor1 {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        //Traditional for loop
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            System.out.println("number = " + number);
        }

        System.out.println();//Print a blank line

        //Enhanced for loop (for-each loop | 'iter'). Iterate over all array elements
        for (int number : numbers) {
            System.out.println("number = " + number);
        }

        //Use traditional for loop when the index is needed
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("number " + i + " 번의 결과는: " + numbers[i]);

        }
    }
}

