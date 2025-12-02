import java.io.Serializable;

public class Account implements Serializable{
    private final int accNumber;
    private String phone;
    private String name;
    private String pin;
    private double balance;

    public Account (int accNumber, String name , String phone, String pin , double balance) {
        this.accNumber=accNumber;
        this.name=name;
        this.phone=phone;
        this.pin=pin;
        this.balance=balance;
    }

    public int getaccNumber(){
        return accNumber;
    }
    public String getname(){
        return name;
    }
    public String getphone(){
        return phone;
    }
    public String getpin(){
        return pin;
    }
    public double getbalance(){
        return balance;
    }
}