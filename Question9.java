package week4;

public class Question9 {
    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18) {
                throw new ArithmeticException("Invalid age");
            }

            System.out.println("You are eligible");
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
