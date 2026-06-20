package core.utilities.logging;

public class ChromeLogger implements ILogger{

    @Override
    public void log(String message) {
        System.out.println("Chrome a loglandı. :"+message);
    }
}
