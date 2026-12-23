package week4;

import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String message) {
        super(message);
    }
}

public class Question6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        try {
            if (num < 0) {
                throw new NegativeNumberException("Negative number is not allowed");
            }

            System.out.println("Number is: " + num);
        }
        catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
