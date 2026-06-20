package dataAccess.concretes;

import core.utilities.DataAccessException;
import core.utilities.db.DbHelper;
import core.utilities.result.ErrorDataResult;
import core.utilities.result.SuccessDataResult;
import dataAccess.abstracts.IAccountDao;
import entities.concretes.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class JdbcAccountDao implements IAccountDao {

    public DbHelper dbHelper;

    public JdbcAccountDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void transferMoney(String fromIban, String toIban, double amount) {
        Connection connection=null;
        try{
            connection=dbHelper.getConnection();
            connection.setAutoCommit(false);
            double currentBalance=0;
            String balanceSql="select balance from accounts where iban=?";
            PreparedStatement blncSmt= connection.prepareStatement(balanceSql);
            blncSmt.setString(1,fromIban);//para cekilecek ibanın balance ı cekiyoruz.
            ResultSet resultSet= blncSmt.executeQuery();
            if (resultSet.next()){
                currentBalance=resultSet.getDouble("balance");//cekilen veriyi değişkene atadık
            }

            if (currentBalance<amount){//eger cekilme yapılacak kişinin parası cekilecek miktardan az ise rollback yapmalı
                connection.rollback();
                throw new SQLException("Yetersiz Bakiye! Mevcut: " + currentBalance);
                //new ErrorDataResult<>(null,"Balance yetersiz !"+currentBalance);
            }//rollback bitti .eger bakiye yetersiz ise burda durduracak

            //şimdi 2 kere  güncelleme yapcaz .1. olarak from olan iban,2. si to olan ibanın balance güncellenecek

            //ilk olarak from olan guncellenecek
            String updateFromSql="update accounts set balance=balance-? where iban=? ";
            try(PreparedStatement fromSmt= connection.prepareStatement(updateFromSql)){
                fromSmt.setDouble(1,amount);//balance dan amount cıkarılacak.
                fromSmt.setString(2,fromIban);//parası cekilecek hesap
                fromSmt.executeUpdate();
            }

            //şimdide para gidecek hesap güncellenecek.yani toIban
            String updateToSql="update accounts set balance=balance+? where iban=? ";
            try(PreparedStatement fromSmt= connection.prepareStatement(updateToSql)){
                fromSmt.setDouble(1,amount);//balance a  amount eklenece.
                fromSmt.setString(2,toIban);//para eklenecek hesap
                fromSmt.executeUpdate();
            }//toIban hesap güncellendi

            //artık commit edebiliriz ve success dondurebiliriz
            connection.commit();
           // new SuccessDataResult<>(" transfer başarılı !" +amount);

        }
        catch (SQLException e){
            safeRollback(connection);
            throw new DataAccessException("veritabanına baglanılamadı",e);
        }

        finally {
            safeClose(connection);
        }

    }

    private  void safeRollback(Connection connection){
        try{
            if (connection!=null){
                connection.rollback();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private  void safeClose(Connection connection){
        try{
            if (connection!=null){
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void add(Account account) {
        String sql ="insert into accounts(iban,balance) values(?,?)";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setString(1, account.getIban());
            statement.setDouble(2, account.getBalance());
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu",e);
        }
    }

    @Override
    public void delete(Account account) {

    }

    @Override
    public void update(Account account) {

    }

    @Override
    public List<Account> getAll() {
        return null;
    }
}
