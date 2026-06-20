package business.concretes;

import business.abstracts.ITransferService;
import core.utilities.audit.abstracts.IAuditLogger;
import core.utilities.db.DbHelper;
import core.utilities.result.DataResult;
import core.utilities.result.ErrorDataResult;
import core.utilities.result.SuccessDataResult;
import dataAccess.abstracts.IAccountDao;
import entities.concretes.Account;

import java.sql.SQLException;

public class TransferManager implements ITransferService {

    private IAccountDao accountDao;
    private IAuditLogger auditLogger;

    public TransferManager(IAccountDao accountDao,IAuditLogger auditLogger) {
        this.accountDao = accountDao;
        this.auditLogger=auditLogger;
    }

    @Override
    public DataResult<String> executeTransfer(String from, String to, double amount) {
        String status="";
        try {
            accountDao.transferMoney(from, to, amount);
            status="Success";
            return new SuccessDataResult<>("Transfer başarılı");
        }
        catch (Exception e){
            status="Failed " ;
            return  new ErrorDataResult<>("Transfer başarısız.Bakiye Yetersiz");
        }

        finally {
            auditLogger.logTransaction(from,to,amount,status);
        }

    }

    @Override
    public void add(Account account) {
        this.accountDao.add(account);
        System.out.println("Veritabanına eklendi : "+account.getIban());
    }


}
