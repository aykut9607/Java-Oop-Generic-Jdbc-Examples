package business;

import entities.Cargo;

public interface ICargoService {

    void addCargo(Cargo cargo);
    void processCargos(String filePath);

}
