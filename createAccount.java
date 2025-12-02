
import java.util.Scanner;

public class createAccount {

 public static void createAccount(Bank bank, Scanner sc) {
    System.out.println("===== Create New Bank Account =====");

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Phone: ");
    String phone = sc.nextLine();

    System.out.print("Enter Initial Deposit: ");
    double amount = sc.nextDouble();
    sc.nextLine();

    System.out.print("Set 4-digit PIN: ");
    String pin = sc.nextLine();

    int accNum = bank.genaccNumber();
    Account newAcc = new Account(accNum, name, phone, pin, amount);

    bank.saveAccount(newAcc);

    System.out.println("\n🎉 Account Created Successfully!");
    System.out.println("Your Account Number: " + accNum);
}

}
