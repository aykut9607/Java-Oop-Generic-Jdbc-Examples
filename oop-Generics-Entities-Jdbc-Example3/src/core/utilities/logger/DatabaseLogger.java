package core.utilities.logger;

public class DatabaseLogger implements ILogger{


    @Override
    public void log(String message) {
        System.out.println("database e loglandı :"+message);
    }
}
