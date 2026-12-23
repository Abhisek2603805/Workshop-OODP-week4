package week4;

public class Question16 {
    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;
            }
            catch (ArithmeticException e) {
                System.out.println("Exception caught");
                throw e;
            }
        }
        catch (ArithmeticException e) {
            System.out.println("Exception rethrown and handled");
        }
    }
}