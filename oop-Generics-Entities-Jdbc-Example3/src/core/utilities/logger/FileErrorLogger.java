package core.utilities.logger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;



public class FileErrorLogger implements ILogger{

    private File file;

    public FileErrorLogger(){//new lendiğinde file dosyası error_log.txt dosyasını tutuyor.
        //eger bunu log metotunun içinde yazsaydık her seferinde dosya olusturcaktı ve maliyetli olacaktı.bunun yerine constructor ile file newlendiği
        //anda direk dosya olusuyor ve oyle kalıyor.boylece sadece bir kere dosya olusuyor.
        this.file=new File("error_log.txt");
        System.out.println("File logger hazırlandı");
    }

    @Override
    public void log(String message) {
        try(BufferedWriter writer= new BufferedWriter(new FileWriter(this.file,true))){
        writer.newLine();
        writer.write(message);
        } catch (IOException e) {
            throw new RuntimeException("Dosyaya baglantıda sorun yaşamndı",e);
        }
            System.out.println("loglama yapıldı:"+message);
    }
}
