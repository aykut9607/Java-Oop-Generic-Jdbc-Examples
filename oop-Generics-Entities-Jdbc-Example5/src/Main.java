import business.SupplyOrderManager;
import business.ISupplyOrderService;
import core.utilities.db.DbHelper;
import core.utilities.loggers.ILogger;
import core.utilities.loggers.OrderFileLogger;
import dataAccess.ICompanyDao;
import dataAccess.ISupplyOrderDao;
import dataAccess.JdbcCompanyDao;
import dataAccess.JdbcSupplyOrderDao;
import entities.BaseCompany;
import entities.SupplyOrder;
import entities.TechCompany;

public class Main {
    public static void main(String[] args) {


//        ICompanyDao companyDao= new JdbcCompanyDao(new DbHelper());
//        ISupplyOrderDao supplyOrderDao =new JdbcSupplyOrderDao(new DbHelper());
//        ILogger logger=new OrderFileLogger();
//
//        BaseCompany company=new TechCompany(3,"apple",1000);
//
//        ISupplyOrderService manager=new SupplyOrderManager(companyDao,supplyOrderDao,logger);
//        manager.add((TechCompany) company);
//
//        manager.createOrder(new SupplyOrder(5,5,100));

        // 1. ALTYAPIYI HAZIRLA (Dependency Injection)
        DbHelper dbHelper = new DbHelper();
        ICompanyDao companyDao = new JdbcCompanyDao(dbHelper);
        ISupplyOrderDao orderDao = new JdbcSupplyOrderDao(dbHelper);
        OrderFileLogger logger = new OrderFileLogger();

        ISupplyOrderService orderService = new SupplyOrderManager(companyDao, orderDao, logger);

        System.out.println("--- B2B Tedarik Sistemi Testi Başlıyor ---");

        // --- SENARYO 1: BAKİYE YETERSİZ (HATA TESTİ) ---
        // Alıcı ID: 1 (Bakiyesi 1000 TL), Satıcı ID: 2, Tutar: 1500 TL
        System.out.println("\n[TEST 1] 1500 TL'lik Sipariş Deneniyor (Bakiye 1000 TL)...");
        try {
            SupplyOrder failOrder = new SupplyOrder(3, 4, 100);
            orderService.createOrder(failOrder);
        } catch (Exception e) {
            // SupplyOrderManager'dan fırlattığın RuntimeException buraya düşecek
            System.err.println("İşlem Başarısız: " + e.getMessage());
        }

        // --- SENARYO 2: BAŞARILI SİPARİŞ ---
        // Alıcı ID: 1 (Bakiyesi 1000 TL), Satıcı ID: 2, Tutar: 500 TL
        System.out.println("\n[TEST 2] 500 TL'lik Sipariş Deneniyor...");
        try {
            SupplyOrder successOrder = new SupplyOrder(5, 6, 100);
            orderService.createOrder(successOrder);
            System.out.println("Tebrikler: Sipariş başarıyla tamamlandı!");
            System.out.println("Lütfen MySQL'den bakiyelerin (500-1500) güncellendiğini kontrol edin.");
        } catch (Exception e) {
            System.err.println("Beklenmedik Hata: " + e.getMessage());
        }

        System.out.println("\n--- Test Bitti. order_logs.txt dosyasını kontrol edin. ---");

        /* DbHelper dbHelper = new DbHelper();
    ICompanyDao companyDao = new JdbcCompanyDao(dbHelper);
    ISupplyOrderDao orderDao = new JdbcSupplyOrderDao(dbHelper);

    // 1. ÖNCE ŞİRKETLERİ KAYDEDELİM (Eğer DB boşsa)
    // Not: ID'leri AUTO_INCREMENT olduğu için constructor'da vermiyoruz
    TechCompany buyer = new TechCompany(0, "Apple", 1000.0);
    TechCompany supplier = new TechCompany(0, "Samsung", 1000.0);

    companyDao.add(buyer); // DB'ye gitti, ID: 1 aldı
    companyDao.add(supplier); // DB'ye gitti, ID: 2 aldı

    System.out.println("Şirketler oluşturuldu. Ticaret başlıyor...");

    // 2. ŞİMDİ SİPARİŞİ TEST EDELİM
    ISupplyOrderService orderService = new SupplyOrderManager(companyDao, orderDao, new OrderFileLogger());

    // Alıcı: 1, Satıcı: 2, Tutar: 500
    SupplyOrder order = new SupplyOrder(1, 2, 500);
    orderService.createOrder(order);*/
    }
}