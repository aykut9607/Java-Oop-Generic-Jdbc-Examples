package business;

import core.utilities.CategoryLimitExceedException;
import core.utilities.logger.ILogger;
import dataAccess.IProductDao;
import entities.Product;

import java.util.List;

public class ProductManager implements IProductService{

    private IProductDao productDao;
    private ILogger logger;

    public ProductManager(IProductDao productDao, ILogger logger) {
        this.productDao = productDao;
        this.logger = logger;
    }

    @Override
    public void add(Product product) {

        List<Product> productsInSameCategory = productDao.getProductsByCategoryId(product.getCategoryId());
        if (productsInSameCategory.size()>=15){
            logger.log("Hata: " + product.getCategoryId() + " nolu kategoride limit doldu.");
            throw new CategoryLimitExceedException("Bir kategoride en fazla 15 ürün olabilir!",null);
        }

        productDao.add(product);
        System.out.println("ürün başarıyla eklendi : "+product.getName());
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) {
        return productDao.getProductsByCategoryId(categoryId);
    }

    @Override
    public List<Product> getAllProducts() {
      return productDao.getAll();
    }


}
