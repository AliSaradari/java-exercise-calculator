import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        boolean running = true;

        System.out.println("=================================");
        System.out.println("   Welcome to Console Calculator");
        System.out.println("=================================");

        while (running) {
            displayMenu();

            int choice = readMenuChoice(scanner);

            if (choice == 7) {
                System.out.println("\nThank you for using the calculator. Goodbye!");
                running = false;
                continue;
            }

            double firstNumber = readNumber(
                    scanner,
                    "Enter the first number: "
            );

            double secondNumber = readNumber(
                    scanner,
                    "Enter the second number: "
            );

            double result;
            String operator;

            switch (choice) {
                case 1:
                    operator = "+";
                    result = calculateAddition(
                            firstNumber,
                            secondNumber
                    );
                    break;

                case 2:
                    operator = "-";
                    result = calculateSubtraction(
                            firstNumber,
                            secondNumber
                    );
                    break;

                case 3:
                    operator = "*";
                    result = calculateMultiplication(
                            firstNumber,
                            secondNumber
                    );
                    break;

                case 4:
                    if (secondNumber == 0) {
                        System.out.println(
                                "\nError: Division by zero is not allowed.\n"
                        );
                        continue;
                    }

                    operator = "/";
                    result = calculateDivision(
                            firstNumber,
                            secondNumber
                    );
                    break;

                case 5:
                    if (secondNumber == 0) {
                        System.out.println(
                                "\nError: Modulus by zero is not allowed.\n"
                        );
                        continue;
                    }

                    operator = "%";
                    result = calculateModulus(
                            firstNumber,
                            secondNumber
                    );
                    break;

                case 6:
                    operator = "^";
                    result = calculatePower(
                            firstNumber,
                            secondNumber
                    );
                    break;

                default:
                    System.out.println("\nInvalid operation.\n");
                    continue;
            }

            displayResult(
                    firstNumber,
                    secondNumber,
                    operator,
                    result
            );
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\nPlease select an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");
        System.out.println("6. Power");
        System.out.println("7. Exit");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Enter your choice (1-7): ");

            if (!scanner.hasNextInt()) {
                System.out.println(
                        "Invalid input. Please enter an integer number."
                );
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice >= 1 && choice <= 7) {
                return choice;
            }

            System.out.println(
                    "Invalid selection. Please choose a number between 1 and 7."
            );
        }
    }

    private static double readNumber(
            Scanner scanner,
            String prompt
    ) {
        while (true) {
            System.out.print(prompt);

            if (scanner.hasNextDouble()) {
                double number = scanner.nextDouble();
                scanner.nextLine();
                return number;
            }

            System.out.println(
                    "Invalid input. Please enter a valid number."
            );
            scanner.nextLine();
        }
    }

    private static void displayResult(
            double firstNumber,
            double secondNumber,
            String operator,
            double result
    ) {
        System.out.printf(
                Locale.US,
                "\nResult: %.2f %s %.2f = %.2f%n%n",
                firstNumber,
                operator,
                secondNumber,
                result
        );
    }

    private static double calculateAddition(
            double firstNumber,
            double secondNumber
    ) {
        return firstNumber + secondNumber;
    }

    private static double calculateSubtraction(
            double firstNumber,
            double secondNumber
    ) {
        return firstNumber - secondNumber;
    }

    private static double calculateMultiplication(
            double firstNumber,
            double secondNumber
    ) {
        return firstNumber * secondNumber;
    }

    private static double calculateDivision(
            double firstNumber,
            double secondNumber
    ) {
        return firstNumber / secondNumber;
    }

    private static double calculateModulus(
            double firstNumber,
            double secondNumber
    ) {
        return firstNumber % secondNumber;
    }

    private static double calculatePower(
            double base,
            double exponent
    ) {
        return Math.pow(base, exponent);
    }
}