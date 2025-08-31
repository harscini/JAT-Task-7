package ExceptionHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNotFound {
    public static void main(String[] args) {
        try {
            // Attempt to open a file named "data.txt"
            File file = new File("data.txt");
            Scanner scanner = new Scanner(file);

            // Read and print contents
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found. Please check the file name or path.");
        }
    }
}