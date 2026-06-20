package core.externalServices;

import core.utilities.results.DataResult;

public interface IMarketSentimentService {

    DataResult<String> getSentimentStatus();//burda T data yı tip olarak String belirledik.
    //doğal olarak bir ai analizi olacagı için bize string acıklama vercek ondan T data yı tip olarak string belirmek mantıklı
}
