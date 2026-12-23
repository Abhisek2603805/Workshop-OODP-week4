package week4;

import java.io.*;

public class Question5 {
    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("test.txt");
            System.out.println("File found");
            file.close();
        }
        catch (IOException e) {
            System.out.println("Checked Exception occurred");
        }

        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception occurred");
        }
    }
}
