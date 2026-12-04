package method;

public class MethodValue2 {
    public static void main(String[] args) {
        int number = 5;

        System.out.println("1. Before changeNumber, number: " + number);
        changeNumber(number);
        System.out.println("4. After changeNumber, number: " + number);
    }

    public static void changeNumber(int number) {
        System.out.println("2. Before changeNumber, number: " + number);
        number = number * 2;
        System.out.println("3. After changeNumber, number: " + number);
    }
}
// Variables with the same name in different methods are independent