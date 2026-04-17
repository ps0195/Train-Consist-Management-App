import java.util.*;
import java.util.stream.*;

class Bogie {
    String name;
    String type;

    // Constructor
    Bogie(String name, String type) {
        this.name = name;
        this.type = type;
    }

    // Getter for type
    public String getType() {
        return type;
    }

    // toString for printing
    public String toString() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {

        // Step 1: Create list of bogies
        List<Bogie> bogies = Arrays.asList(
                new Bogie("B1", "AC"),
                new Bogie("B2", "Non-AC"),
                new Bogie("B3", "AC"),
                new Bogie("B4", "Sleeper"),
                new Bogie("B5", "Sleeper")
        );

        // Step 2 & 3: Convert to stream and apply groupingBy
        Map<String, List<Bogie>> groupedBogies =
                bogies.stream()
                        .collect(Collectors.groupingBy(b -> b.getType()));

        // Step 4 & 5: Print grouped result
        groupedBogies.forEach((type, list) -> {
            System.out.println(type + " -> " + list);
        });

        // Program continues...
    }
}