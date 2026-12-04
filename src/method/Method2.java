package method;

public class Method2 {
    public static void main(String[] args) {
        printHeader();
        System.out.println("Program is working now !");
        printFooter();
    }
    public static void printHeader() {
        System.out.println("= start a program =");
        return; // in void method you can omit it

    }
    public static void printFooter() {
        System.out.println("= Exit a program =");
    }
}
