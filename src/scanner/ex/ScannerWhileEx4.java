package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalCost = 0;


        while (true) {
            System.out.println(" 1: Insert item,  2: payment,  3: exit program");
            int option = input.nextInt();

            if (option == 1) {
                input.nextLine();  // Consume the remaining newline.


                System.out.print("Enter the name of item: ");
                String item = input.nextLine();

                System.out.print("Enter the price of item: ");
                int price = input.nextInt();

                System.out.print("Enter the quantity: ");
                int quantity = input.nextInt();

                totalCost += price * quantity;

                System.out.println("Item: " + item + "Price: " + price + "Quantity: " + quantity + "Total: " + totalCost);

            } else if (option == 2) {
                System.out.println("totalCost = " + totalCost);
                totalCost = 0; // initialize

            } else if (option == 3) {
                break;
            } else {
                System.out.println("Invalid input");
            }

        }
        System.out.println("Exiting the program");
    }
}
