package entities;

import core.IEntity;

public class Product implements IEntity {

    private int productId;
    private String name;
    private int stockCount;

    public Product(int productId, String name, int stockCount) {
        this.setProductId(productId);
        this.setName(name);
        this.setStockCount(stockCount);
    }

    public Product(String name, int stockCount) {
        this.setName(name);
        this.setStockCount(stockCount);
    }

    public int getProductId() {return productId;}
    public void setProductId(int productId) {this.productId = productId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public int getStockCount() {return stockCount;}
    public void setStockCount(int stockCount) {this.stockCount = stockCount;}
}
