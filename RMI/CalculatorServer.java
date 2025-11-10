import java.rmi.*;
import java.rmi.registry.*;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create the implementation object
            CalculatorImplementation calc = new CalculatorImplementation();

            // Create registry on port 1099
            LocateRegistry.createRegistry(1099);

            // Bind the remote object with a name
            Naming.rebind("rmi://localhost:1099/CalculatorService", calc);

            System.out.println("Calculator Server is ready...");
        } catch (Exception e) {
            System.out.println("Server Exception: " + e);
        }
    }
}
