package entities;

import core.IEntity;

public class Customer implements IEntity {

    private int id;
    private String nationalId;
    private String fullName;

    public Customer(int id, String nationalId, String fullName) {
        this.id = id;
        this.nationalId = nationalId;
        this.fullName = fullName;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getNationalId() {return nationalId;}
    public void eetNationalId(String nationalId) {this.nationalId = nationalId;}

    public String getFullName() {return fullName;}
    public void setFullName(String fullName) {this.fullName = fullName;}
}
