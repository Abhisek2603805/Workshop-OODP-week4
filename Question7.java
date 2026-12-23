package week4;
public class Question7 {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception handled");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception handled");
        }
        catch (Exception e) {
            System.out.println("Other Exception handled");
        }
    }
}
