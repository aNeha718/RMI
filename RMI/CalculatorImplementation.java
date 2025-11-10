import java.rmi.*;
import java.rmi.server.*;

public class CalculatorImplementation extends UnicastRemoteObject implements CalculatorInterface {

    protected CalculatorImplementation() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {
        System.out.println("Adding " + a + " and " + b);
        return a + b;
    }

    public int subtract(int a, int b) throws RemoteException {
        System.out.println("Subtracting " + a + " and " + b);
        return a - b;
    }

    public int multiply(int a, int b) throws RemoteException {
        System.out.println("Multiplying " + a + " and " + b);
        return a * b;
    }

    public double divide(int a, int b) throws RemoteException {
        System.out.println("Dividing " + a + " by " + b);
        if (b == 0) throw new ArithmeticException("Division by zero not allowed");
        return (double) a / b;
    }
}
