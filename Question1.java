package week4;

public class Question1 {
    public static void main(String[] args) {

        System.out.println("Exception and Error");

        // Exception example
        int a = 10;
        int b = 0;

        try {
            int result = a / b;
        }
        catch (ArithmeticException e) {
            System.out.println("This is an Exception");
        }

        // Error example
        System.out.println("Error is a serious problem in Java");
    }
}