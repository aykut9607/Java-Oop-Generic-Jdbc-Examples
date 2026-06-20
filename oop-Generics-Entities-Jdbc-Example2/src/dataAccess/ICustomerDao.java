package dataAccess;

import core.IEntityRepository;
import entities.Customer;

public interface ICustomerDao extends IEntityRepository<Customer> {

    boolean checkNationalIdExists(String nationalId);
}
