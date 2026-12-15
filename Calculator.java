import java.util.Scanner;

class Calculator {
    public float addition(float a, float b) {
        return a + b;
    }

    public float subtract(float a, float b) {
        return a - b;
    }

    public float multiply(float a, float b) {
        return a * b;
    }

    public float division(float a, float b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        while (true) {
            System.out.print(
                "1. Addition\n"
                + "2. Subtraction\n"
                + "3. Multiplication\n"
                + "4. Division\n"
                + "5. Exit\n"
                + "Choose an option: "
            );

            int option = scanner.nextInt();
            if (option == 5) {
                break;
            }

            System.out.print("Enter first number: ");
            float first = scanner.nextFloat();
            System.out.print("Enter second number: ");
            float second = scanner.nextFloat();

            switch (option) {
                case 1:
                    System.out.println("Result: " + calculator.addition(first, second));
                    break;
                case 2:
                    System.out.println("Result: " + calculator.subtract(first, second));
                    break;
                case 3:
                    System.out.println("Result: " + calculator.multiply(first, second));
                    break;
                case 4:
                    if (second == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.println("Result: " + calculator.division(first, second));
                    }
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }

        scanner.close();
    }
}