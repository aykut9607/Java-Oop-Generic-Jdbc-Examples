package business;

import core.utilities.results.DataResult;
import core.utilities.results.SuccessDataResult;
import dataAccess.IOrderDao;
import dataAccess.IProductDao;
import entities.Order;
import entities.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderManager implements IOrderService{

    IOrderDao orderDao;

    public OrderManager(IOrderDao orderDao, IProductDao productDao) {
        this.orderDao = orderDao;
    }

    @Override
    public DataResult<List<Order>> processBasket(List<Order> orders) {
        System.out.println("Sepet kontrolü başlıyor...");

        // İş katmanı burada ek kontroller yapabilir (Örn: Max sepet tutarı)

        // Asıl işi DAO'daki Transactional metoda delege ediyoruz
        return orderDao.createBulkOrders(orders);
    }
}
