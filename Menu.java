import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Bank bank = new Bank();

    while (true) {
        System.out.println("\n===== BANK MENU =====");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                createAccount(bank, sc);
                break;
            case 2:
                Account acc = login(bank, sc);
                if (acc != null) {
                    accountMenu(bank, acc, sc);
                }
                break;
            case 3:
                System.out.println("👋 Exiting. Goodbye!");
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }
}

}
