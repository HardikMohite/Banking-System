import java.util.Scanner;

public class AccountMenu {

    public static void run(Bank bank, Account acc, Scanner sc) {

        while (true) {
            System.out.println("\n===== ACCOUNT MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover input

            switch (choice) {
                case 1:
                    checkBalance(acc);
                    break;

                case 2:
                    deposit(bank, acc, sc);
                    break;

                case 3:
                    withdraw(bank, acc, sc);
                    break;

                case 4:
                    changePIN(bank, acc, sc);
                    break;

                case 5:
                    System.out.println("👋 Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // 1. Check balance
    private static void checkBalance(Account acc) {
        System.out.println("💰 Current Balance = " + acc.getBalance());
    }

    // 2. Deposit
    private static void deposit(Bank bank, Account acc, Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0) {
            System.out.println("❌ Invalid amount.");
            return;
        }

        acc.setBalance(acc.getBalance() + amount);
        bank.updateAccount(acc);
        System.out.println("✅ Deposit successful!");
    }

    // 3. Withdraw
    private static void withdraw(Bank bank, Account acc, Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0 || amount > acc.getBalance()) {
            System.out.println("❌ Invalid or insufficient amount.");
            return;
        }

        acc.setBalance(acc.getBalance() - amount);
        bank.updateAccount(acc);
        System.out.println("✅ Withdrawal successful!");
    }

    // 4. Change PIN
    private static void changePIN(Bank bank, Account acc, Scanner sc) {
        System.out.print("Enter Old PIN: ");
        String oldPin = sc.nextLine();

        if (!acc.getPin().equals(oldPin)) {
            System.out.println("❌ Incorrect old PIN!");
            return;
        }

        System.out.print("Enter New PIN: ");
        String newPin = sc.nextLine();

        acc.setPin(newPin);
        bank.updateAccount(acc);

        System.out.println("✅ PIN updated successfully!");
    }
}
