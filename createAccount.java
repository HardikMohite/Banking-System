import java.util.Scanner;

public class CreateAccount {

    public static void run(Bank bank, Scanner sc) {

        System.out.println("===== Create New Bank Account =====");

        // User name
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        // User phone
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        // Initial deposit
        System.out.print("Enter Initial Deposit: ");
        double amount = sc.nextDouble();
        sc.nextLine(); // Clear buffer

        // PIN
        System.out.print("Set 4-digit PIN: ");
        String pin = sc.nextLine();

        // Generate unique account number
        int accNum = bank.genaccNumber();

        // Create account object
        Account newAcc = new Account(accNum, name, phone, pin, amount);

        // Save using serialization
        bank.saveAccount(newAcc);

        // Success message
        System.out.println("\n🎉 Account Created Successfully!");
        System.out.println("Your Account Number: " + accNum);
    }
}
