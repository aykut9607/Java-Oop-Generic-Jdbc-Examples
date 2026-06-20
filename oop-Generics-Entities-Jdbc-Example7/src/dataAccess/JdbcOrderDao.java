package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.db.DbHelper;
import core.utilities.results.DataResult;
import core.utilities.results.ErrorDataResult;
import core.utilities.results.SuccessDataResult;
import entities.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcOrderDao implements IOrderDao{

    private DbHelper dbHelper;

    public JdbcOrderDao(DbHelper helper){
        this.dbHelper=helper;
    }

    @Override
    public void add(Order order) {
        String sql ="insert into orders(product_id,amount) values(?,?)";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1, order.getProductId());
            statement.setInt(2, order.getAmount());
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu",e);
        }
    }

    @Override
    public void delete(Order order) {

    }

    @Override
    public void update(Order order) {

    }

    @Override
    public List<Order> getAll() {
        return List.of();
    }

    @Override
    public DataResult<List<Order>> createBulkOrders(List<Order> orders) {
        //fonksiyon order listesi ve bir result doncek aslında.parametre olarak da order listesi alması lazım
        //neden order listesi alıyor.cunku 1 seferde  değilde 2-3 seferde toplam order gecicekler.
        // ornek olarak ilkden new Order(1,4); new Order(1,7); dediğinde aslında iki kere product id si 1 olan üründen 11 tane sipariş gec diyor
        //bundan dolayı birden fazla oldugu için Bu iki order ı tutan bir List<Order> sınıfı yani Order listesi olcak

            Connection connection=null;//ilkden kapalı
            try{
                connection= dbHelper.getConnection();//şimdi actık baglantıyı
                connection.setAutoCommit(false);//otomatik kaydetmeyi kapattık biz acıp kapatcaz


                for (Order order:orders){//dongu kaç tane order listesi varsa o kadar doncek
                    //ornek biz new Order(1,4); new Order(1,7); yaptık o zaman iki kere bu order nesnesini doncek
                    int currentStock=0;
                    String stockSql="select stock_count from products where product_id=?";//orderın gecerli olması için belirtilen product id nin stock_count a bakcaz
                    try(PreparedStatement stockSmt=connection.prepareStatement(stockSql)){
                        stockSmt.setInt(1,order.getProductId());
                        ResultSet resultSet= stockSmt.executeQuery();
                        if (resultSet.next()){
                            currentStock=resultSet.getInt("stock_count");
                        }
                    }//stock sayısını cektik artık.

                    //kontrol etme zamanı.
                    if (currentStock< order.getAmount()){//eger ki stock girilen order amaount dan kucukse yeterli stock yok aslında hata vercek.
                        connection.rollback();//hersey aslında hatalıydı geriye al dicez stock yetmedi cunku.
                        return new ErrorDataResult<>(null,"Stok Yetersiz !"+order.getProductId());//error oldugu için
                        //return olarak data gondermiyoruz,hata mesajı olarak da stok yetersiz deyip stok adedini gosterdik.
                    }//if bitti

                    //bu donguden cıkarsa ekleme ,sonra da update yapıcak.ilk olarak ekleme yapmalı cunku stok update ancak ekleme basarılıysa yapılmalı

                    String insertSql="insert into orders (product_id,amount) values(?,?)";
                    try(PreparedStatement orderSmt= connection.prepareStatement(insertSql)){
                        orderSmt.setInt(1,order.getProductId());
                        orderSmt.setInt(2,order.getAmount());
                        orderSmt.executeUpdate();
                    }//ekleme yapıldı

                    //şimdi guncelleme yapılacak

                    String updateSql="update products set stock_count=stock_count-? where product_id=?";
                    //product tablosundaki stock sayısı amaount kadar azaltılacak yani order daki amount kadar.hangi product ın stock azaltılcak diğer ? işareti de ordan geliyor
                    try(PreparedStatement orderSmt= connection.prepareStatement(updateSql)){
                        orderSmt.setInt(1,order.getAmount());
                        orderSmt.setInt(2,order.getProductId());
                        orderSmt.executeUpdate();
                    }//update yapıldı try bitti.

                }//for dongusu bitti
                 //dongu bittiyse o zaman onay vercez yani ekleme yapabilmesi lazım ondan commit dicez
                connection.commit();
                return  new SuccessDataResult<>(orders,"tüm sepet basarıyla işlendi");//return olarak order lara sahip olan orders listesini ve mesaj return ediyor.
                //ayrıca success return edicek

                //ana try bitti.

            }catch (SQLException exception){//burda yukarıdaki hataları yakalıyoruz ama asagıdaki rollback ler için ekstra bir catch yazmak zorunda kaldık
                safeRollback(connection);
                throw new DataAccessException("veritabanı hatası",exception);
            }

            finally {
               safeClose(connection);
            }
    }

    private void safeRollback(Connection connection) {
      try {
        if (connection != null) connection.rollback();
     }
      catch (SQLException e) {
        e.printStackTrace(); // Sadece konsola bas, akışı bozma
       }
    }

    private void safeClose(Connection connection) {
    try {
        if (connection != null) connection.close();
      }
    catch (SQLException e) {
        e.printStackTrace(); // Sadece konsola bas, akışı bozma
       }
    }
}
