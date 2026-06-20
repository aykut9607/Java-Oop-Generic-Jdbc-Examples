package dataAccess;

import core.IEntityRepository;
import entities.Product;

import java.util.List;

public interface IProductDao extends IEntityRepository<Product> {

    List<Product>getProductsByCategoryId(int categoryId);
}
