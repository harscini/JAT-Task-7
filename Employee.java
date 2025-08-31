package ExceptionHandling;
import java.util.*;

public class Employee {
    public static void main(String[] args) {
        // Create TreeMap with employee ID as key and name as value
        TreeMap<Integer, String> employeeMap = new TreeMap<>();

        // Add employee entries
        employeeMap.put(101, "Karthik");
        employeeMap.put(102, "Arun");
        employeeMap.put(103, "Priya");
        employeeMap.put(104, "Harscini");

        // Extract names into a List
        List<String> names = new ArrayList<>(employeeMap.values());

        // Sort names alphabetically
        Collections.sort(names);

        // Print sorted names
        System.out.println("Employee names in alphabetical order:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}