import java.rmi.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Lookup the remote object
            CalculatorInterface calc = (CalculatorInterface) Naming.lookup("rmi://localhost:1099/CalculatorService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            System.out.println("Choose operation: +  -  *  /");
            char op = sc.next().charAt(0);

            switch (op) {
                case '+':
                    System.out.println("Result: " + calc.add(a, b));
                    break;
                case '-':
                    System.out.println("Result: " + calc.subtract(a, b));
                    break;
                case '*':
                    System.out.println("Result: " + calc.multiply(a, b));
                    break;
                case '/':
                    System.out.println("Result: " + calc.divide(a, b));
                    break;
                default:
                    System.out.println("Invalid Operator!");
            }

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Exception: " + e);
        }
    }
}
