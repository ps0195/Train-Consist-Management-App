import java.util.*;

class Bogie {
    String name;
    int capacity;

    // Constructor
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // Getter
    public int getCapacity() {
        return capacity;
    }
}

public class Main {
    public static void main(String[] args) {

        // Step 1: Create list of bogies
        List<Bogie> bogies = Arrays.asList(
                new Bogie("B1", 72),
                new Bogie("B2", 64),
                new Bogie("B3", 72),
                new Bogie("B4", 80)
        );

        // Step 2,3,4: Stream -> map -> reduce
        int totalCapacity = bogies.stream()
                .map(b -> b.getCapacity())   // extract capacity
                .reduce(0, Integer::sum);   // sum all values

        // Step 5: Display result
        System.out.println("Total Seating Capacity: " + totalCapacity);

        // Program continues...
    }
}