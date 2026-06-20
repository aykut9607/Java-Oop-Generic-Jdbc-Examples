import business.CargoManager;
import business.ICargoService;
import core.utilities.DbHelper;
import dataAccess.ICargoDao;
import dataAccess.JdbcCargoDao;
import entities.Cargo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ICargoDao dao=new JdbcCargoDao(new DbHelper());
        ICargoService manager=new CargoManager(dao);

//        Cargo cargo1=new Cargo("1234567",true);
//        Cargo cargo2=new Cargo("12345678",true);
//        Cargo cargo3=new Cargo("123456789",true);
//
//        System.out.println("--------------");
//        manager.addCargo(cargo1);
//        System.out.println("--------------");
//        manager.addCargo(cargo2);
//        System.out.println("--------------");
//        manager.addCargo(cargo3);

        manager.processCargos("cargos.txt");

    }
}