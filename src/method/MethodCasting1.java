package method;

public class MethodCasting1 {
    public static void main(String[] args) {
        double number2 = 1.5;
        //printNumber(number); // compile-time Error: incompatible types
        printNumber((int) number2); // 명시적 형변환 (Explicit type casting)

    }
    public static void printNumber(int number1) {
        System.out.println("number: " + number1);
    }
}
