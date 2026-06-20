package core.externalServices;

import core.utilities.results.DataResult;
import core.utilities.results.ErrorDataResult;
import core.utilities.results.SuccessDataResult;

public class MockMarketSentimentManager implements IMarketSentimentService{

    private double sonuc;

    public MockMarketSentimentManager() {
        double sonuc= Math.random();
        this.sonuc = sonuc;
        //her seferinde manager cagırldıgında bu metot calısmasın.manager calıstırıldıgında bir kere calıssın ve o deger sabit kalsın.
    }

    @Override
    public DataResult<String> getSentimentStatus() {//burda dataresult içindeki tipi yani T data yı string olarak belirledik
        //yani boğa ayı gibi veri gircez T data olarak
        if (sonuc>=0.5){return new SuccessDataResult("bullish",true,"boğa piyasası");}//true yazmamıza gerek yok zaten hepsinde success true
        else {return new ErrorDataResult("bearish","ayı piyasası");}//bunda da success hep false
    }
}
