package business;

import core.externalServices.IMarketSentimentService;
import core.utilities.results.DataResult;
import core.utilities.results.ErrorDataResult;
import core.utilities.results.SuccessDataResult;
import dataAccess.IUserDao;
import entities.User;

public class FinancialAdvisoryManager implements IFinancialAdvisoryService {

    private IUserDao userDao;
    private IMarketSentimentService marketSentimentService;

    public FinancialAdvisoryManager(IUserDao userDao, IMarketSentimentService marketSentimentService) {
        this.userDao = userDao;
        this.marketSentimentService = marketSentimentService;
    }

    @Override
    public DataResult<User> analyzeAndSaveUser(User user) {
        if (user.getMonthlyIncome() <= 0) {
            return new ErrorDataResult<User>(null, "Gelir sıfır veya eksi olamaz");
        }
        if ((user.getTotalDebt() / user.getMonthlyIncome() > 0.4) || marketSentimentService.getSentimentStatus().isSuccess()==false) {
            return new ErrorDataResult<User>(null, "kullanıcı finansal olarak riskli");
        }
            return new SuccessDataResult<User>(user, true,"bullish");
    }

    public void register(User user){
        DataResult<User> result = analyzeAndSaveUser(user);
        //if(analyzeAndSaveUser(user).isSuccess()==false) bu yanlıs cunku metot tektardan cagrılıyor
        //bu tur durumlarda metotu değişkene at oyle eriş direk metotu cagırıp if içinde veriye bakma cunku oyle defalarca kez cagırılır
        // ve onceki metotta cıkan veriyi de ezer dolayısıyla yanlıs calısır.
        if(result.isSuccess()==false){
            System.out.println("şartlar sağlanamadı. : "+result.getMessage());
        }
        else {
            userDao.add(user);
            System.out.println("ekleme basarılı :" +result.getData().getName());
            System.out.println("durum : "+result.getMessage());
        }
    }


}
