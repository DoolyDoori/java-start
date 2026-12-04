package array.ex;

import java.util.Scanner;

public class ProductAdminEx {
    public static void main(String[] args) {
        int maxItems = 10;
        String[] itemNames = new String[maxItems];
        int[] itemPrices = new int[maxItems];
        int itemCount = 0;

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Select item | 2. Item list | 0. exit");
            System.out.print("Select an menu: ");
            int menu = scanner.nextInt();
            scanner.nextLine();

            if (menu == 0) {
                System.out.println("Exiting the program..");
                break;
            } else if (menu == 1) {
                if (itemCount >= maxItems) {
                    System.out.println("Item can't be register more than 10");
                    continue;
                }

                System.out.print("Enter the name of item: ");
                itemNames[itemCount] = scanner.nextLine();

                System.out.print("Enter the price of item: ");
                itemPrices[itemCount] = scanner.nextInt();

                itemCount++;

                System.out.println();

            } else if (menu == 2) {
                if (itemCount == 0) {
                    System.out.println("The item list is empty");
                    continue;
                }

                System.out.println("[item list]");
                System.out.println();

                for (int i = 0; i < itemCount; i++) {
                    System.out.println(itemNames[i] + ": ₩" + itemPrices[i]);
                }
                System.out.println(" \n ---- End of list ----\n");


            } else {
                System.out.println("Invalid input");
            }

        }
    }
}
