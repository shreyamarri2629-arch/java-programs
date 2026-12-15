import java.util.Scanner;

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

class ATM {
    double balance;

    ATM(double balance) {
        this.balance = balance;
    }

    void checkBalance() {
        System.out.println("Current Balance = " + balance);
    }

    void withdraw(double amount) throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance. Withdrawal cannot be completed."
            );
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Amount withdrawn = " + amount);
        System.out.println("Remaining balance = " + balance);
    }
}

class ATMDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(10000);

        int choice;
        double amount;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {

                if (choice == 1) {
                    atm.checkBalance();
                }
                else if (choice == 2) {

                    System.out.print("Enter withdrawal amount: ");
                    amount = sc.nextDouble();

                    atm.withdraw(amount);
                }
                else if (choice == 3) {
                    System.out.println("Thank you for using the ATM.");
                }
                else {
                    System.out.println("Invalid choice.");
                }

            }
            catch (InsufficientBalanceException e) {
                System.out.println("Exception: " + e.getMessage());
            }

        } while(choice! = 3);
    }
}

