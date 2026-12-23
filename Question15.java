package week4;
public class Question15 {

    static void method1() throws ArithmeticException {
        int result = 10 / 0;
    }

    static void method2() throws ArithmeticException {
        method1();
    }

    public static void main(String[] args) {

        try {
            method2();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception propagated and handled");
        }
    }
}
