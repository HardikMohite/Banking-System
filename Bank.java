
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Random;

public class Bank {

    private final String accountfolder = "Accounts";

    public Bank() {
        File folder = new File(accountfolder);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }
    public int genaccNumber() {
        Random r = new Random();
        return 100000 + r.nextInt(900000);
    }

    public void saveAccount(Account acc) {
        try {
            FileOutputStream fos = new FileOutputStream(accountfolder + "/" + acc.getAccNumber() + ".ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(acc);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Error saving Account: " + e.getMessage());
        }
    }

    public Account loadAccount(int accNumber) {
        try {
            File file = new File(accountfolder + "/" + accNumber + ".ser");
            if (!file.exists()) {
                return null;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            Account acc = (Account) ois.readObject();

            ois.close();
            fis.close();

            return acc;

        } catch (Exception e) {
            System.out.println("Error loading Account: " + e.getMessage());
            return null;
        }
    }
    public void updateAccount(Account acc) {
        try {
            FileOutputStream fos = new FileOutputStream(accountfolder + "/" + acc.getAccNumber() + ".ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(acc);

            oos.close();
            fos.close();

        } catch (Exception e) {
            System.out.println("Error updating Account: " + e.getMessage());
        }
    }
}
