import java.util.HashMap;
import java.util.Map;

public class EmployeeHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> employees = new HashMap<>();
        
        employees.put(101, "John Smith");
        employees.put(102, "Sarah Johnson");
        employees.put(103, "Michael Brown");
        employees.put(104, "Emily Davis");
        employees.put(105, "David Wilson");
        
        System.out.println("Employee Records:");
        System.out.println("=================");
        System.out.println(employees);
        System.out.println();
        
        System.out.println("Iteration using keySet():");
        System.out.println("-------------------------");
        for (Integer id : employees.keySet()) {
            System.out.println("Employee ID: " + id + " | Name: " + employees.get(id));
        }
        System.out.println();
        System.out.println("Iteration using entrySet():");
        System.out.println("---------------------------");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }
        System.out.println();
        
        System.out.println("Total Employees: " + employees.size());
        
        int searchId = 103;
        if (employees.containsKey(searchId)) {
            System.out.println("Employee " + searchId + " found: " + employees.get(searchId));
        }
        
        String searchName = "Emily Davis";
        if (employees.containsValue(searchName)) {
            System.out.println("Employee name '" + searchName + "' exists in the database");
        }
    }
}
