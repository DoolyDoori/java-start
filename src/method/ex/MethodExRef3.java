package method.ex;

public class MethodExRef3 {
    public static void main(String[] args) {

        int balance = 10000;

        balance = deposit(balance, 2000);
        balance = withdraw(balance, 3000);

        System.out.println("Final balance : KRW " + balance);
    }

    public static int deposit(int balance, int amount) {
        balance += amount;
        System.out.println("KRW " + amount + " was deposited. Current balance is: KRW " + balance);
        return balance;
    }

    public static int withdraw(int balance, int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("KRW " + amount + " was withdrawn. current balance is: KRW " + balance);
        } else {
            System.out.println("Insufficient funds. Your Total balance is: " + balance);
        }
        return balance;
    }
}
