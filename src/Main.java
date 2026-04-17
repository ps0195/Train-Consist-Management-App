import java.util.ArrayList;
import java.util.List;

// Bogie class
class Bogie {
    String type;
    String cargo;

    Bogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class Main {
    public static void main(String[] args) {

        // Create list of goods bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Cylindrical", "Petroleum"));
        bogies.add(new Bogie("Box", "Coal"));
        bogies.add(new Bogie("Flat", "Steel"));

        // Validate safety rules using allMatch()
        boolean isSafe = bogies.stream().allMatch(b ->
                (!b.type.equals("Cylindrical")) ||
                        (b.type.equals("Cylindrical") && b.cargo.equals("Petroleum"))
        );

        // Display result
        if (isSafe) {
            System.out.println("Train is SAFE");
        } else {
            System.out.println("Train is NOT SAFE");
        }
    }
}