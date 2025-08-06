import java.util.Scanner;

public class ATM {
    private static int balance = 100000;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    withdraw(sc);
                    break;
                case 3:
                    deposit(sc);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
        sc.close();
    }
    public static void checkBalance() {
        System.out.println("Current balance: " + balance);
    }
    public static void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        int amount = sc.nextInt();
        while (amount > balance || amount <= 0) {
            if (amount > balance) {
                System.out.println("Insufficient funds. Try a smaller amount.");
            } else {
                System.out.println("Invalid amount. Enter a positive value.");
            }
            System.out.print("Enter amount to withdraw: ");
            amount = sc.nextInt();
        }
        balance -= amount;
        System.out.println("Withdrawal successful! New balance: " + balance);
    }

    public static void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        int amount = sc.nextInt();
        while (amount <= 0) {
            System.out.println("Invalid amount. Enter a positive value.");
            System.out.print("Enter amount to deposit: ");
            amount = sc.nextInt();
        }
        balance += amount;
        System.out.println("Deposit successful! New balance: " + balance);
    }
}