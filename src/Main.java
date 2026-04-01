import java.util.LinkedHashSet;

public class TrainFormation {
    public static void main(String[] args) {

        // Create LinkedHashSet
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // محاولة إضافة مكرر
        train.add("Sleeper"); // Duplicate (ignored automatically)

        // Print final formation
        System.out.println("Train Formation:");
        for (String bogie : train) {
            System.out.println(bogie);
        }
    }
}