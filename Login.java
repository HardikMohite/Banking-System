import java.util.Scanner;

public class Login {

    public static Account run(Bank bank, Scanner sc) {

        System.out.println("\n===== LOGIN =====");

        // Enter account number
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();  // clear input buffer

        // Enter PIN
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        // Load account from file
        Account acc = bank.loadAccount(accNo);

        // Check if account exists
        if (acc == null) {
            System.out.println("❌ Account not found!");
            return null;
        }

        // Validate PIN
        if (!acc.getPin().equals(pin)) {
            System.out.println("❌ Incorrect PIN!");
            return null;
        }

        // Success
        System.out.println("\n✅ Login Successful! Welcome " + acc.getName());
        return acc;
    }
}
