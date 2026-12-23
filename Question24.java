package week4;

public class Question24 {
    public static void main(String[] args) {

        int a = 20;
        int b = 0;

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues normally");
        System.out.println("Program completed successfully");
    }
}
