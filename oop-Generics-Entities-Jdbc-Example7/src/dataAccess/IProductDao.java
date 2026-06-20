package dataAccess;

import core.IEntityRepository;
import entities.Product;

public interface IProductDao extends IEntityRepository<Product> {

    Product getProductById(int productId);//product id ile ürünün stock adedini kontrol edicez
    void updateStockCount(int productId,double newStockCount);

}
