package core.utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class DbHelper {

    private String userName="root";
    private String password="asd123";
    private String connectionUrl;

    public DbHelper(){
        this.connectionUrl=loadConfigFromFile();//dbhelper newlendiği anda loadConfigFromFile() calıscak
        //ve bu metot da bir string return edicek ve hafızada tutacak
        //bu string veriyi de parametre olarak drivermanager da kullancaz
    }

    private String loadConfigFromFile(){
        File file = new File("db_config.txt"); // Proje kök dizinine göre göreceli yol vermek daha sağlıklıdır.
        try {
            Scanner reader = new Scanner(file);
            String connectionLine = null;
            while (reader.hasNextLine()) {
                connectionLine = reader.nextLine();
            }
            System.out.println("Konfigürasyon dosyası belleğe alındı.");
            reader.close(); // Scanner'ı kapatmak iyi bir pratiktir.
            // System.out.println("Bağlantı dosyası başarıyla okundu: " + connectionLine);
            return connectionLine;
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException("Veritabanı ayar dosyası bulunamadı",e);
        }

    }
    //eger fonksyon static olsaydı değişkenleri de static yapacaktık cunku değişkenler sınıf new lendiğinde olusur ama metot
    // static oldugu için newlenmeden olusacak.dolayısıyla metotda static olmayan değişkenlere yani username ve passworda erişemeyiz

    public Connection  getConnection() {
        try {
            // URL, Kullanıcı Adı, Şifre sırasıyla veriyoruz ve oluşan bağlantıyı Return ediyoruz.
            //Connection connection = DriverManager.getConnection(connectionUrl, userName, password);
            System.out.println("Veritabanıyla bağlantı yapıldı!");
            return DriverManager.getConnection(connectionUrl,userName,password);

        } catch (SQLException e) {
            throw new RuntimeException("Veritabanına bağlanılamadı!",e);
        }
    }
}
