package week4;

public class Question10 {

    static void checkNumber() throws ArithmeticException {
        int result = 10 / 0;
    }

    public static void main(String[] args) {

        try {
            checkNumber();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled in main method");
        }
    }
}
