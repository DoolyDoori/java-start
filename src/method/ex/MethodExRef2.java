package method.ex;

public class MethodExRef2 {
    public static void main(String[] args) {

        printMessage("Hello World!", 3);
        printMessage("Hi", 7);
    }

    public static void printMessage(String message, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }

    }

}
