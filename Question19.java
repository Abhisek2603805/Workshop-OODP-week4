package week4;

import java.util.Scanner;

public class Question19 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            System.out.println("You entered: " + num);
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
        }

        sc.close();
    }
}