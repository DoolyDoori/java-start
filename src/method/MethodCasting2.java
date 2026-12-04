package method;

public class MethodCasting2 {
    public static void main(String[] args) {
        int number1 = 100;
        printNumber(number1);

    }
    public static void printNumber(double number) { // Implicit type conversion
        System.out.println("number: " + number);
    }
}


