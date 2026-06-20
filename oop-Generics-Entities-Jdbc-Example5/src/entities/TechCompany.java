package entities;

public class TechCompany extends BaseCompany implements IBuyerCompany,ISupplierCompany{

    public TechCompany(int id, String name, double balance) {
        super(id, name, balance);
    }
    public TechCompany(String name, double balance) {
        super( name, balance);
    }

    @Override
    public boolean checkBalance(double amount) {//getById ile şirketin balance ı cektik.
        // eger alınacak ürün fiyatı şirketin balance dan az ise false return eder
        if (amount<getBalance())
        return true;
        else return false;
    }

    @Override
    public boolean hasStock(int productId, int quantity) {//suan product diye bir ürün yok amac olursa diye de sablon eklendi
        //eger olsaydı products tablosu cekecektik ve product ile aynı getById gibi bir product return edip
        // onun stock adedini ,alınmak istenen adet le karsılastıracaktık
        return true;
    }
}
