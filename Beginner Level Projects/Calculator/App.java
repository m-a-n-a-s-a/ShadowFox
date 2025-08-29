import core.*;
import errors.*;
import inpout.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n====== Calculator Menu ======");
            System.out.println("1. Arithmetic");
            System.out.println("2. Scientific");
            System.out.println("3. Conversions");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice=scanner.nextInt();
            // try {
            //     choice = scanner.nextInt();
            // } catch (Exception e) {
            //     scanner.nextLine(); // clear invalid input
            //     NoChoice.handle();
            //     continue;
            // }

            switch (choice) {
                case 1:
                    handleArithmetic(scanner);
                    break;
                case 2:
                    handleScientific(scanner);
                    break;
                case 3:
                    handleConversions(scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting Calculator...");
                    break;
                default:
                    NoChoice.handle();
            }
        }

        scanner.close();
    }

    private static void handleArithmetic(Scanner scanner) {
        System.out.println("\n--- Arithmetic Operations ---");
        System.out.println("Choose operation: +, -, *, /");
        char op = scanner.next().charAt(0);

        try {
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            switch (op) {
                case '+':
                    System.out.println("Result: " + BasicsOps.add(a, b));
                    break;
                case '-':
                    System.out.println("Result: " + BasicsOps.subtract(a, b));
                    break;
                case '*':
                    System.out.println("Result: " + BasicsOps.multiply(a, b));
                    break;
                case '/':
                    System.out.println("Result: " + BasicsOps.divide(a, b));
                    break;
                default:
                    throw new InvalidException("Invalid arithmetic operation.");
            }

        } catch (ArithmeticException | InvalidException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine(); // clear input buffer
        }
    }

    private static void handleScientific(Scanner scanner) {
        System.out.println("\n--- Scientific Operations ---");
        System.out.println("1. Square Root");
        System.out.println("2. Power");

        try {
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    double num = scanner.nextDouble();

                    System.out.println("Square Root: " + ScientificOperation.sqrt(num));
                    break;
                case 2:
                    System.out.print("Enter base: ");
                    double base = scanner.nextDouble();
                    System.out.print("Enter exponent: ");
                    double exp = scanner.nextDouble();
                    System.out.println("Result: " + ScientificOperation.power(base, exp));
                    break;
                default:
                    NoChoice.handle();
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void handleConversions(Scanner scanner) {
        System.out.println("\n--- Conversion Operations ---");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. USD to EUR");

        try {
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Celsius: ");
                    double c = scanner.nextDouble();
                    System.out.println("Fahrenheit: " + Converters.celsiusToFahrenheit(c));
                    break;
                case 2:
                    System.out.print("Enter Fahrenheit: ");
                    double f = scanner.nextDouble();
                    System.out.println("Celsius: " + Converters.fahrenheitToCelsius(f));
                    break;
                case 3:
                    System.out.print("Enter USD: ");
                    double usd = scanner.nextDouble();
                    System.out.println("EUR: " + Converters.usdToEur(usd));
                    break;
                default:
                    NoConversion.handle();
            }

        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }
}
