package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.print("Enter the price of product (type -1 for exit): ");
            int price = input.nextInt();

            if (price == -1 ) {
                break;
            }
            System.out.print("Enter the quantity (type -1 for exit): ");
            int quantity = input.nextInt();

            if (quantity == -1 ) {
                break;
            }
            int totalPrice = price * quantity;

            System.out.println("Total cost is : " + totalPrice);

        }
        System.out.println("Exiting the program");
    }
}
