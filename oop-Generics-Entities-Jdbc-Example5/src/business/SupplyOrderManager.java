package business;

import core.utilities.loggers.ILogger;
import dataAccess.ICompanyDao;
import dataAccess.ISupplyOrderDao;
import entities.*;

public class SupplyOrderManager implements ISupplyOrderService {

    private ICompanyDao companyDao;
    private ISupplyOrderDao orderDao;
    private ILogger logger;
    public SupplyOrderManager(ICompanyDao companyDao,ISupplyOrderDao orderDao , ILogger logger) {
        this.companyDao = companyDao;
        this.orderDao=orderDao;
        this.logger = logger;
    }

    @Override
    public void add(TechCompany techCompany) {
            companyDao.add(techCompany);
            System.out.println("şirket eklendi : "+ techCompany.getName());
    }

    @Override
    public void createOrder(SupplyOrder order) {
        BaseCompany buyer = companyDao.getById(order.getBuyerId());
        BaseCompany supplier = companyDao.getById(order.getSupplierId());

        IBuyerCompany buyerRole = (IBuyerCompany) buyer;//tip donusumu yaptık.cunku tech company hem bir şirket hem de bir alıcı ve satıcı olabilir.
        ISupplierCompany supplierRole = (ISupplierCompany) supplier;
        if (!buyerRole.checkBalance(order.getAmount())) {
            throw new RuntimeException("Hata: Alıcının bakiyesi yetersiz!");
        }

        if (!supplierRole.hasStock(1, 1)) { // Ürün id'sini rastgele 1 verdik
            throw new RuntimeException("Hata: Satıcının stoğu yetersiz!");
        }

        // 4. Eğer her şey tamamsa bakiyeleri güncelle
        double newBuyerBalance = buyer.getBalance() - order.getAmount();
        double newSupplierBalance = supplier.getBalance() + order.getAmount();

        companyDao.updateBalance(buyer.getId(), newBuyerBalance);
        companyDao.updateBalance(supplier.getId(), newSupplierBalance);

        orderDao.add(order);
        logger.log(buyer.getName() + " -> " + supplier.getName() + " ticaret tamamlandı.");


    }

}
