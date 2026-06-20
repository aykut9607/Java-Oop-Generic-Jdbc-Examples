package core.utilities;

import entities.Cargo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CargoFileReader {
    File file;

    public CargoFileReader(){
        this.file=new File("cargos.txt");
        System.out.println("Okunacak dosya alındı");
    }

    public List<Cargo>readFromTxt(String filePath){
        List<Cargo>cargos=new ArrayList<>();
        try(Scanner reader=new Scanner(file))
        {
            while (reader.hasNextLine()){
                String line=reader.nextLine();
                String []parts=line.split(";");
                if (parts.length==2){
                    String trackingNo=parts[0];
                    boolean status=Boolean.parseBoolean(parts[1]);
                    cargos.add(new Cargo(trackingNo,status));
                }
            }
                System.out.println("Dosya okuma tamamlandı.kargo sayısı: "+ cargos.size());
        } catch (FileNotFoundException e) {
            throw new RuntimeException("dosya bulunamadı");
        }

            return cargos;
    }
}
