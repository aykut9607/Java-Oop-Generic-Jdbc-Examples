package core.utilities.results;

public class ErrorDataResult <T> extends DataResult <T>{
    //public class ErrorDataResult extends DataResult <User> da diyebilirdik ama bu sınıfı sınırlamıs olurduk .mimari
    //acıdan cok sürdürülebilir değil ondan bunu da T tipi yaptık.belki ilerde List<User> alcak ondan sınırlamadık

    public ErrorDataResult(T data, String message) {
        super(data, false,message);
    }

    public ErrorDataResult(T data) {
        super(data, false);
    }

    public ErrorDataResult(String message) {
        super(null, false,message);
    }

    public ErrorDataResult() {
        super(null, false);
    }

}
