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
            sc.nextLine();  // clear buffer

            switch (choice) {

                case 1:
                    CreateAccount.run(bank, sc);   // corrected
                    break;

                case 2:
                    Account acc = Login.run(bank, sc);  // corrected
                    if (acc != null) {
                        AccountMenu.run(bank, acc, sc); // corrected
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
