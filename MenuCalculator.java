import java.util.Scanner;
public class MenuCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;
	
        while (keepRunning) {
            // Display the menu
            System.out.println("\n--- MENU-DRIVEN CALCULATOR ---");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Modulus (%)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");
            
            int choice = scanner.nextInt();

            // Exit the program immediately if option 6 is selected
            if (choice == 6) {
                System.out.println("Exiting the calculator. Goodbye!");
                keepRunning = false;
                continue;
            }

            // Check for invalid menu choices before asking for numbers
            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice! Please select an option between 1 and 6.");
                continue;
            }

            // Input numbers
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            // Perform calculation based on choice
            switch (choice) {
                case 1:
                    System.out.println("Result: " + num1 + " + " + num2 + " = " + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Result: " + num1 + " - " + num2 + " = " + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Result: " + num1 + " * " + num2 + " = " + (num1 * num2));
                    break;
                case 4:
                    // Handle division by zero
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + (num1 / num2));
                    }
                    break;
                case 5:
                    // Handle modulus by zero
                    if (num2 == 0) {
                        System.out.println("Error: Modulus by zero is not allowed.");
                    } else {
                        System.out.println("Result: " + num1 + " % " + num2 + " = " + (num1 % num2));
                    }
                    break;
            }
        }
        scanner.close();
    }
}

