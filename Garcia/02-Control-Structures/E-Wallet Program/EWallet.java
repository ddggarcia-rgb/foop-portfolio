import java.util.Scanner;

public class EWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = sc.nextDouble();
        int choice = sc.nextInt();

        while (choice != 4) {
            if (choice == 1) {
                double amount = sc.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
            } else if (choice == 2) {
                double amount = sc.nextDouble();
                if (balance >= amount) {
                    balance -= amount;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                } else {
                    System.out.println("Payment declined. Not enough balance.");
                }
            } else if (choice == 3) {
                System.out.printf("Balance: P%.2f%n", balance);
            } else {
                System.out.println("Invalid choice.");
            }
            choice = sc.nextInt();
        }

        System.out.println("Thank you!");
        System.out.printf("Final Balance: P%.2f%n", balance);

        sc.close();
    }
}