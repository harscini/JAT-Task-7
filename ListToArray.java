package ExceptionHandling;
import java.util.*;

public class ListToArray {
    public static void main(String[] args) {
        // Create a List of Strings
        List<String> nameList = new ArrayList<>();
        nameList.add("Harscini");
        nameList.add("Karthik");
        nameList.add("Priya");
        nameList.add("Arun");

        // Convert List to Array
        String[] nameArray = nameList.toArray(new String[0]);

        // Print the array elements
        System.out.println("Names in the array:");
        for (String name : nameArray) {
            System.out.println(name);
        }
    }
}