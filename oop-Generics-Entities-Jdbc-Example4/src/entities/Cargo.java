package entities;

import core.IEntity;

public class Cargo implements IEntity {

    private int id;
    private String trackingNumber;
    private boolean status;

    public Cargo(int id, String trackingNumber, boolean status) {
        this.id = id;
        this.trackingNumber = trackingNumber;
        this.status = status;
    }

    public Cargo(String trackingNumber, boolean status) {
        this.trackingNumber = trackingNumber;
        this.status = status;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getTrackingNumber() {return trackingNumber;}
    public void setTrackingNumber(String trackingNumber) {this.trackingNumber = trackingNumber;}

    public boolean isStatus() {return status;}
    public void setStatus(boolean status) {this.status = status;}
}
