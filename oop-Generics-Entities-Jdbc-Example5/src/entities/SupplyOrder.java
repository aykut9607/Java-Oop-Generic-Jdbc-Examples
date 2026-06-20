package entities;

import core.IEntity;

public class SupplyOrder implements IEntity {

    private int id;
    private int buyerId;
    private int supplierId;
    private double amount;

    public SupplyOrder(int id, int buyerId, int supplierId, double amount) {
        this.setId(id);
        this.setBuyerId(buyerId);
        this.setSupplierId(supplierId);
        this.setAmount(amount);
    }

    public SupplyOrder(int buyerId, int supplierId, double amount) {
        this.setBuyerId(buyerId);
        this.setSupplierId(supplierId);
        this.setAmount(amount);
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getBuyerId() {return buyerId;}
    public void setBuyerId(int buyerId) {this.buyerId = buyerId;}

    public int getSupplierId() {return supplierId;}
    public void setSupplierId(int supplierId) {this.supplierId = supplierId;}

    public double getAmount() {return amount;}
    public void setAmount(double amount) {this.amount = amount;}
}
