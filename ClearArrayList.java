package ExceptionHandling;
import java.util.ArrayList;

public class ClearArrayList {
    public static void main(String[] args) {
        // Create an ArrayList of Strings
        ArrayList<String> names = new ArrayList<>();

        // Add elements to the ArrayList
        names.add("Harscini");
        names.add("Arun");
        names.add("Priya");
        names.add("Karthik");

        // Display original list
        System.out.println("Original ArrayList: " + names);

        // Remove all elements
        names.clear();

        // Display list after clearing
        System.out.println("ArrayList after removing all elements: " + names);
    }
}
