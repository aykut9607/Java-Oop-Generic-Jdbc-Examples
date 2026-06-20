import business.CustomerManager;
import business.ICustomerService;
import core.exceptions.CustomerAlreadyExistsException;
import core.utilities.DbHelper;
import core.utilities.logging.FileLogger;
import dataAccess.ICustomerDao;
import dataAccess.JdbcCustomerDao;
import entities.Customer;


public class Main {
    public static void main(String[] args) throws CustomerAlreadyExistsException {
       ICustomerDao dao=new JdbcCustomerDao(new DbHelper());
       ICustomerService manager=new CustomerManager(dao,new FileLogger());
        Customer customer1=new Customer(7,"0123456788999","patrick jane");
        Customer customer2=new Customer(8,"012345678999","denzel washington");
        Customer customer3=new Customer(9,"0123456789999","kurt ahmet");

        manager.add(customer1);
        System.out.println("-------");
        manager.add(customer2);
        System.out.println("-------");
        manager.add(customer3);







    }
}