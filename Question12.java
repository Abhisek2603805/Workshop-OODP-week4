package week4;

public class Question12 {

    static int display() {
        try {
            System.out.println("Inside try block");
            return 10;
        }
        finally {
            System.out.println("Finally block executed");
        }
    }

    public static void main(String[] args) {

        int result = display();

        System.out.println("Result: " + result);
    }
}