package method;

public class Method1Ref {
    public static void main(String[] args) {

        int sum1 = add(5, 10);
        System.out.println("Result 1:  " + sum1);

        int sum2 = add(15, 20);
        System.out.println("Result 2: " + sum2);


        }
        //add method
        public static int add(int a , int b) {
            System.out.println(a + "+" + b + " execute calculate");
            int sum = a + b;
            return sum;
    }
}
