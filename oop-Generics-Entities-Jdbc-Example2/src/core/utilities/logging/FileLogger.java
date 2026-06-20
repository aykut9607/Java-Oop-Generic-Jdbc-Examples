package core.utilities.logging;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLogger implements ILogger{


    @Override
    public void log(String message) {
        LocalDateTime now = LocalDateTime.now();//şimdiki zamanı al
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");//zaman formatı
        String formattedDate = now.format(formatter);
        String logEntry = "[" + formattedDate + "] - " + message;

        File file =new File("logs.txt");
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(file,true))){
        writer.newLine();
        writer.write(logEntry);
        }
        catch (IOException e) {
            throw new RuntimeException("Dosyaya erişilemedi",e);
        }
        System.out.println("Müşteri loglandı . "+logEntry);

    }
}
