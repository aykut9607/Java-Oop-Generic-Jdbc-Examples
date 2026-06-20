import business.FinancialAdvisoryManager;
import business.IFinancialAdvisoryService;
import core.externalServices.IMarketSentimentService;
import core.externalServices.MockMarketSentimentManager;
import core.utilities.db.DbHelper;
import dataAccess.IUserDao;
import dataAccess.JdbcUserDao;
import entities.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        IUserDao dao=new JdbcUserDao(new DbHelper());
        IMarketSentimentService mock=new MockMarketSentimentManager();
        IFinancialAdvisoryService manager=new FinancialAdvisoryManager(dao,mock);

        User user1=new User("mike",300,1000,90);
        User user2=new User("jane",300,1000,90);
        User user3=new User("cho",600,1100,90);
        User user4=new User("conley",600,1100,90);

        manager.analyzeAndSaveUser(user1);
        manager.analyzeAndSaveUser(user2);
        manager.analyzeAndSaveUser(user3);
        manager.analyzeAndSaveUser(user4);

        System.out.println("------------");
        manager.register(user1);
        System.out.println("------------");
        manager.register(user2);
        System.out.println("------------");
        manager.register(user3);
        System.out.println("------------");
        manager.register(user4);



    }
}