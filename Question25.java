package week4;

public class Question25 {

    static void checkAge(int age) throws ArithmeticException {
        if (age < 18) {
            throw new ArithmeticException("Age is below 18");
        }

        System.out.println("Eligible for voting");
    }

    public static void main(String[] args) {

        try {
            checkAge(16);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}