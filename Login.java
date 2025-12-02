import java.util.Scanner;

public class Login {
    public static Account login(Bank bank, Scanner sc) {
    System.out.print("Enter Account Number: ");
    int accNo = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter PIN: ");
    String pin = sc.nextLine();

    Account acc = bank.loadAccount(accNo);

    if (acc == null) {
        System.out.println("❌ Account not found!");
        return null;
    }

    if (!acc.getpin().equals(pin)) {
        System.out.println("❌ Incorrect PIN!");
        return null;
    }

    System.out.println("\n✅ Login Successful! Welcome " + acc.getname());
    return acc;
}

}
