package week4;


class Question23AgeException extends Exception {
    Question23AgeException(String message) {
        super(message);
    }
}

class Question23MarksException extends Exception {
    Question23MarksException(String message) {
        super(message);
    }
}

public class Question23 {
    public static void main(String[] args) {

        int age = 16;
        int marks = 120;

        try {
            if (age < 18) {
                throw new Question23AgeException("Invalid age");
            }

            if (marks > 100) {
                throw new Question23MarksException("Invalid marks");
            }

            System.out.println("Valid information");
        }
        catch (Question23AgeException e) {
            System.out.println(e.getMessage());
        }
        catch (Question23MarksException e) {
            System.out.println(e.getMessage());
        }
    }
}