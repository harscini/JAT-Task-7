package ExceptionHandling;
import java.util.Scanner;

// Custom Exception Class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Main Class
public class InvalidAge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input from user
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            // Check age validity
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above to proceed.");
            }

            System.out.println("Access granted. You are eligible!");

        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } finally {
            scanner.close();
        }
    }
}