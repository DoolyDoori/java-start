package method;

public class Overloading2 {
    public static void main(String[] args) {
        myMethod(1, 1.2);
        myMethod(1.2, 1);
    }

    public static void myMethod(double number1, int number2) {
        System.out.println("double number1, int number2");

    }

    public static void myMethod(int number1, double number2) {
        System.out.println("int number1, double number2");
    }
}
