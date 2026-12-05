package method.ex;

import java.util.Scanner;

public class MethodEx4 {
    public static void main(String[] args) {
        int balance = 0;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("===============================================");
            System.out.println("1.Deposit 2.Withdraw 3.Check Balance 4. Exit");
            System.out.println("===============================================");
            System.out.println("Select a menu option: ");

            int choice = scanner.nextInt();
            int amount;

            switch (choice) {
                case 1:
                    System.out.print("Deposit amount: ");
                    amount = scanner.nextInt();
                    balance = deposit(balance, amount);
                    break;
                case 2:
                    System.out.print("Withdraw amount: ");
                    amount = scanner.nextInt();
                    balance = withdraw(balance, amount);
                    break;
                case 3:
                    System.out.println("Current balance : KRW " + balance);
                    break;
                case 4:
                    System.out.println("\n Exiting the program..");
                    return;
                default:
                    System.out.println("Invalid input. Try again.");

            }
        }
    }

    public static int deposit(int balance, int amount) {
        balance += amount;
        System.out.println("KRW " + amount + " was deposited. Current balance is: KRW " + balance);
        return balance;
    }

    public static int withdraw(int balance, int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("KRW " + amount + " was withdrawn. Current balance is: KRW " + balance);
        } else {
            System.out.println("Insufficient funds. Your total balance is: " + balance);
        }
        return balance;
    }
}
