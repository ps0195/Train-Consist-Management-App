// Custom Runtime Exception
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Bogie class
class Bogie {
    String shape;
    String cargo;

    Bogie(String shape) {
        this.shape = shape;
    }

    // Method to assign cargo safely
    void assignCargo(String cargo) {
        try {
            // Rule: Rectangular bogie cannot carry Petroleum
            if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo: Petroleum cannot be assigned to Rectangular bogie");
            }

            this.cargo = cargo;
            System.out.println("Cargo assigned: " + cargo + " to " + shape + " bogie");

        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment process completed.\n");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // Create bogies
        Bogie b1 = new Bogie("Cylindrical");
        Bogie b2 = new Bogie("Rectangular");

        // Assign cargo
        b1.assignCargo("Petroleum");   // valid
        b2.assignCargo("Petroleum");   // invalid, will trigger exception

        // Program continues
        System.out.println("Program continues safely...");
    }
}