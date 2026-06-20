package entities.concretes;

import core.IEntity;

public class Account implements IEntity {

    private String iban;
    private double balance;

    public Account(String iban, double balance) {
        this.iban = iban;
        this.balance = balance;
    }

    public String getIban() {return iban;}
    public void setIban(String iban) {this.iban = iban;}

    public double getBalance() {return balance;}
    public void setBalance(double balance) {this.balance = balance;}

}
