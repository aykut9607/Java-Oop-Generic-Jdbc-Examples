import business.abstracts.ITransferService;
import business.concretes.TransferManager;
import core.utilities.audit.concretes.FileAuditLogger;
import core.utilities.db.DbHelper;
import core.utilities.result.DataResult;
import dataAccess.abstracts.IAccountDao;
import dataAccess.concretes.JdbcAccountDao;
import entities.concretes.Account;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        IAccountDao dao= new JdbcAccountDao(new DbHelper());
        ITransferService manager= new TransferManager(dao,new FileAuditLogger());

        /* Account account1= new Account("TR1001",1000);
        Account account2= new Account("TR1002",2000);
        Account account3= new Account("TR1003",3000);
        Account account4= new Account("TR1004",4000);*/

        DataResult result=manager.executeTransfer("TR1003","TR1004",500);

        if (result.isSuccess())
            System.out.println("İşlem onaylandı \n "+result.getMessage());

        else
            System.out.println("Rollback yapıldı \n "+result.getMessage());

    }
}