package dataAccess;

import core.IEntityRepository;
import core.utilities.results.DataResult;
import entities.Order;

import java.util.List;

public interface IOrderDao extends IEntityRepository<Order> {

    DataResult<List<Order>> createBulkOrders(List<Order> orders);
}
