import business.IProductService;
import business.ProductManager;
import core.utilities.DbHelper;
import core.utilities.logger.FileErrorLogger;
import dataAccess.IProductDao;
import dataAccess.JdbcProductDao;
import entities.Product;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        IProductDao dao=new JdbcProductDao(new DbHelper());
        IProductService manager=new ProductManager(dao,new FileErrorLogger());

        //Product product1=new Product(1,"apple",1000);
        Product product2=new Product(2,"samsung",2000);
        Product product3=new Product(3,"xaomi",3000);

        System.out.println("aynı kategorideki ürünler: ");
        List<Product>productsByCategory=new ArrayList<Product>();
        productsByCategory=manager.getProductsByCategory(product3.getCategoryId());
        for (Product product:productsByCategory){
            System.out.println(product.getId()+" "+product.getCategoryId()+" "+product.getName()+" "+product.getPrice());
        }

        System.out.println("----------------");
        System.out.println("bütün ürünler: ");
        List<Product>productsAll=new ArrayList<Product>();
        productsAll=manager.getAllProducts();

        for (Product product:productsAll){
            System.out.println(product.getId()+" "+product.getCategoryId()+" "+product.getName()+" "+product.getPrice());
        }

        for (int i=0;i<16;i++){
           manager.add(product2);
       }

        productsAll=manager.getAllProducts();









    }
}