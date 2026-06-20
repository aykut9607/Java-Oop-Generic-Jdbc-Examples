package business;

import entities.Product;

import java.util.List;

public interface IProductService {

    void add(Product product);
    List <Product>getProductsByCategory(int categoryId);
    List<Product>getAllProducts();
}
