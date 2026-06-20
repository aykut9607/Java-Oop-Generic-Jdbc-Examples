package core.utilities.audit.concretes;

import core.utilities.audit.abstracts.IAuditLogger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileAuditLogger implements IAuditLogger {

    private File file;

    public FileAuditLogger (){
        file=new File("logger.txt");
    }

    @Override
    public void logTransaction(String from, String to, double amount, String status) {
        LocalDateTime now = LocalDateTime.now();//şimdiki zamanı al
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");//zaman formatı
        String formattedDate = now.format(formatter);
        String logData="",dataWithDate="";

       try( BufferedWriter writer=new BufferedWriter(new FileWriter(this.file,true))){
            writer.newLine();
           logData=from + " | " + to + " | " + amount + " | " + status;
           dataWithDate= "[" + formattedDate + "] - " + logData;
            writer.write(dataWithDate);
       }
       catch (IOException exception){
           throw new RuntimeException("Dosya bulunamadı ",exception);
       }
        System.out.println("Transfer loglandı . "+dataWithDate);
    }
}
