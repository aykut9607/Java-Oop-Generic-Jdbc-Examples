package dataAccess.abstracts;

import core.IEntityRepository;
import entities.concretes.Account;

public interface IAccountDao extends IEntityRepository<Account> {

    void transferMoney(String fromIban,String toIban,double amount);
}
