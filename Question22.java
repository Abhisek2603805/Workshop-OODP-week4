package week4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Question22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        try {
            File file = new File("src/week4/" + filename);
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        sc.close();
    }
}