package entities;

import core.IEntity;

public class Order implements IEntity {

    private int id;
    private int productId;
    private int amount;

    public Order(int id, int productId, int amount) {
        this.setId(id);
        this.setProductId(productId);
        this.setAmount(amount);
    }

    public Order(int productId, int amount) {
        this.setProductId(productId);
        this.setAmount(amount);
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getProductId() {return productId;}
    public void setProductId(int productId) {this.productId = productId;}

    public int getAmount() {return amount;}
    public void setAmount(int amount) {this.amount = amount;}
}
