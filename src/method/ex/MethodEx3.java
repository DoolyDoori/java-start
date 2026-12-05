package method.ex;

public class MethodEx3 {
    public static void main(String[] args) {

        int balance = 1000;

        // Deposit KRW 1000
        int depositAmount = 1000;
        balance += depositAmount;
        System.out.println("KRW " + depositAmount + " was deposited. Current balance KRW " + balance);

        // Withdraw KRW 2000
        int withdrawAmount = 2000;
        if (balance >= withdrawAmount) {
            balance -= withdrawAmount;
            System.out.println("KRW " + withdrawAmount + " was withdrawn. Current balance is KRW " + balance);
        } else {
            System.out.println("Insufficient funds. Your total balance is: "+ balance);
        }
        System.out.println();
        System.out.println("Total balance: KRW " + balance);

    }
}
