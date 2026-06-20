package business;

import core.utilities.results.DataResult;
import entities.Order;
import entities.Product;

import java.util.List;

public interface IOrderService {

    public DataResult<List<Order>> processBasket(List<Order> orders);
}
