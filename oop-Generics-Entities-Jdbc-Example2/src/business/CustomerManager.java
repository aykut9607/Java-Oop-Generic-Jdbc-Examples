package business;

import core.exceptions.CustomerAlreadyExistsException;
import core.utilities.logging.ILogger;
import dataAccess.ICustomerDao;
import entities.Customer;

public class CustomerManager implements ICustomerService {

    private ICustomerDao customerDao;
    private ILogger logger;

    public CustomerManager(ICustomerDao customerDao, ILogger logger) {
        this.customerDao = customerDao;
        this.logger = logger;
    }

    @Override
    public void add(Customer customer) throws CustomerAlreadyExistsException {
        if (customerDao.checkNationalIdExists(customer.getNationalId())){//true ise hata vercek
            throw new CustomerAlreadyExistsException("Bu Tc mevcut",null);
        }//false ise ekleme yapcak
             customerDao.add(customer);
        System.out.println("Customer eklendi : "+customer.getFullName());
             logger.log(customer.getFullName());
    }

    @Override
    public void delete(Customer customer) {
        customerDao.delete(customer);
        System.out.println("Customer silindi: "+customer.getFullName());
    }

    @Override
    public void listAll() {

    }
}
