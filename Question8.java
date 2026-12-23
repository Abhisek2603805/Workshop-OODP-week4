package week4;

public class Question8 {
    public static void main(String[] args) {

        try {
            int arr[] = {10, 20, 30};

            try {
                int result = 10 / 0;
            }
            catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception handled");
            }

            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception handled");
        }
    }
}
