package week4;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Question18 {
    public static void main(String[] args) {

        int age = 16;

        try {
            if (age < 18) {
                throw new InvalidAgeException("Invalid age: Must be 18 or above");
            }

            System.out.println("Person is eligible");
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}