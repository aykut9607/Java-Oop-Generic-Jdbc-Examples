package business;

import entities.BaseCompany;
import entities.SupplyOrder;
import entities.TechCompany;

public interface ISupplyOrderService {

    void createOrder(SupplyOrder order);
    void add(TechCompany echCompany);
}
