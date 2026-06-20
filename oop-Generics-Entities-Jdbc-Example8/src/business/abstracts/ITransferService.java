package business.abstracts;

import core.utilities.result.DataResult;
import entities.concretes.Account;

public interface ITransferService {

    DataResult<String>executeTransfer(String from,String to,double amount);
    void add(Account account);
}
