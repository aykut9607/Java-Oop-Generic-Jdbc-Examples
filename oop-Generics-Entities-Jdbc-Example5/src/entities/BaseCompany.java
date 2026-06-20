package entities;

import core.IEntity;

public class BaseCompany implements IEntity {

    private int id;
    private String name;
    private double balance;

    public BaseCompany(int id, String name, double balance) {
        this.setId(id);
        this.setName(name);
        this.setBalance(balance);
    }

    public BaseCompany(String name, double balance) {
        this.setName(name);
        this.setBalance(balance);
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public double getBalance() {return balance;}
    public void setBalance(double balance) {this.balance = balance;}
}
