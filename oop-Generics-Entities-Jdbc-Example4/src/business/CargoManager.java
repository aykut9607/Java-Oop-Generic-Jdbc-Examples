package business;

import core.utilities.CargoFileReader;
import dataAccess.ICargoDao;
import entities.Cargo;

import java.util.List;

public class CargoManager implements ICargoService{

    private ICargoDao cargoDao;

    public CargoManager (ICargoDao cargoDao){
        this.cargoDao=cargoDao;
    }

    @Override
    public void addCargo(Cargo cargo) {
        //cargoDao.add(cargo);
        //System.out.println("Cargo eklendi : "+cargo.getTrackingNumber());
    }

    @Override
    public void processCargos(String filePath) {
        CargoFileReader cargoFileReader=new CargoFileReader();//Stateless oldugu için newlenebilir
        List<Cargo>cargos=cargoFileReader.readFromTxt(filePath);
        System.out.println("Toplu kargo aktarımı baslıyor ...");

        for (Cargo cargo:cargos){
            //this.addCargo(cargo);
           cargoDao.add(cargo);
        }
        System.out.println("Toplu aktarım başarıyla bitti.");
    }
}
