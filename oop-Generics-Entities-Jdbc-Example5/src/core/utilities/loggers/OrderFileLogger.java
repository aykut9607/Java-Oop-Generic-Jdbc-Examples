package core.utilities.loggers;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class OrderFileLogger implements ILogger{

    private File file;

    public OrderFileLogger() {
        this.file = new File("order_logs.txt");
        System.out.println("Order için FileLogger dosyası hazırlandı");
    }


    @Override
    public void log(String message) {
        try (BufferedWriter writer= new BufferedWriter(new FileWriter(file,true))){
            writer.newLine();
            writer.write(message);
            System.out.println("loglama yapıldı");
        }

        catch (IOException e){
            throw  new RuntimeException("Dosyaya ulaşılamadı",e);
        }


    }
}
