package business;

import core.exceptions.CustomerAlreadyExistsException;
import entities.Customer;

public interface ICustomerService {

    void add(Customer customer) throws CustomerAlreadyExistsException;
    void delete(Customer customer);
    void listAll();
}
