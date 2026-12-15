import java.util.Scanner;
interface Payment {
    void pay(double amount);
}

class Card implements Payment {
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount + " made using Card.");
    }
}

class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount + " made using UPI.");
    }
}

class NetBanking implements Payment {
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount + " made using Net Banking.");
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Card");
        System.out.println("2. UPI");
        System.out.println("3. Net Banking");

        System.out.print("Enter your payment method: ");
        int choice = sc.nextInt();

        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();

        Payment payment;

        if (choice == 1) {
            payment = new Card();
        }
        else if (choice == 2) {
            payment = new UPI();
        }
        else if (choice == 3) {
            payment = new NetBanking();
        }
        else {
            System.out.println("Invalid payment method.");
            return;
        }
        payment.pay(amount);
    }
}
