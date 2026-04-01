import java.util.ArrayList;

public class TrainApp {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create ArrayList
        ArrayList<String> bogies = new ArrayList<>();

        // Add bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Display list after insertion
        System.out.println("Bogies after adding: " + bogies);

        // Remove a bogie
        bogies.remove("AC Chair");

        // Check if Sleeper exists
        System.out.println("Sleeper exists: " + bogies.contains("Sleeper"));

        // Display final list
        System.out.println("Final bogies: " + bogies);
    }
}