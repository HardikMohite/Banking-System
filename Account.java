import java.io.Serializable;

public class Account implements Serializable {

    private final int accNumber;
    private String phone;
    private String name;
    private String pin;
    private double balance;

    public Account(int accNumber, String name, String phone, String pin, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.phone = phone;
        this.pin = pin;
        this.balance = balance;
    }

    // Getters
    public int getAccNumber() {
        return accNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
