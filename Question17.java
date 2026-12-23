package week4;

class MyCustomException extends Exception {
    MyCustomException(String message) {
        super(message);
    }
}

public class Question17 {
    public static void main(String[] args) {

        try {
            int age = 15;

            if (age < 18) {
                throw new MyCustomException("Age must be 18 or above");
            }

            System.out.println("Eligible");
        }
        catch (MyCustomException e) {
            System.out.println(e.getMessage());
        }
    }
}
