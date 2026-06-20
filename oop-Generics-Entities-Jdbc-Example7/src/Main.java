import business.IOrderService;
import business.OrderManager;
import core.utilities.db.DbHelper;
import core.utilities.results.DataResult;
import dataAccess.IOrderDao;
import dataAccess.IProductDao;
import dataAccess.JdbcOrderDao;
import dataAccess.JdbcProductDao;
import entities.Order;
import entities.Product;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        IOrderDao orderDao=new JdbcOrderDao(new DbHelper());
        IProductDao productDao=new JdbcProductDao(new DbHelper());
        IOrderService manager=new OrderManager(orderDao,productDao);

        // SENARYO: Ürün ID 1 (iPhone) stoğu veritabanında 10 olsun.
        List<Order> sepet = new ArrayList<>();

        sepet.add(new Order(1,6));//product id 1 apple ve ondan 15 tane var
        sepet.add(new Order(1,6));// sepet listesine iki order attık .

        DataResult<List<Order>>result= manager.processBasket(sepet);
        //burda  DataResult<List<Order>>orders derken bize bir boolean donen,birden fazla Order Listesi verisine sahip bir sonuc return edicek
        //manager da zaten boyle bir deger return ediyor ama bizden parametre olarak bir List<Order> istiyordu yani birden fazla Order a sahip bir Dizi.
        //yeni yarattıgımız sepet de zaten bir Order dizisi.

        if (result.isSuccess()){//eger işlem basarılıysa
            System.out.println("işlem basarılı : "+result.getMessage());
        }

        else {
            // BURASI ÇALIŞMALI!
            System.err.println("BAŞARISIZ (ROLLBACK ÇALIŞTI): " + result.getMessage());
            System.out.println("Hata İspatı: Veritabanındaki 'orders' tablosunu kontrol et, BOMBOŞ olmalı.");
            System.out.println("Hata İspatı 2: 'products' tablosunda stok hala 15 olarak kalmalı.");
        }

    }
}