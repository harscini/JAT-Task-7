package ExceptionHandling;
public class IndexOutOfBound {
    public static void main(String[] args) {
        // Example 1: ArrayIndexOutOfBoundsException
        try {
            int[] numbers = {10, 20, 30};
            System.out.println("Accessing 5th element: " + numbers[4]); // Invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: " + e.getMessage());
        }

        // Example 2: StringIndexOutOfBoundsException
        try {
            String text = "Hello";
            System.out.println("Accessing 10th character: " + text.charAt(9)); // Invalid index
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String Error: " + e.getMessage());
        }
    }
}