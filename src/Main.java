import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Create HashMap
        HashMap<String, Integer> bogieMap = new HashMap<>();

        // Add bogie-capacity pairs
        bogieMap.put("Sleeper", 72);
        bogieMap.put("AC Chair", 78);
        bogieMap.put("First Class", 24);

        // Display bogie capacities
        System.out.println("Bogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : bogieMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}