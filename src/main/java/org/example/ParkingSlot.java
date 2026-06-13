package org.example;

import java.time.LocalTime;

public class ParkingSlot {
    public ParkingSlot(Vehicle vh, LocalTime entryTIme, Boolean status, int spotId) {
        this.vh = vh;
        this.entryTIme = entryTIme;
        this.status = status;
        this.spotId=spotId;
    }

    public Vehicle getVh() {
        return vh;
    }

    public void setVh(Vehicle vh) {
        this.vh = vh;
    }

    public LocalTime getEntryTIme() {
        return entryTIme;
    }

    public void setEntryTIme(LocalTime entryTIme) {
        this.entryTIme = entryTIme;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public int getSpotId() {
        return spotId;
    }

    public void setSpotId(int spotId) {
        spotId = spotId;
    }

    int spotId;
    Vehicle vh;
    LocalTime entryTIme;
    Boolean status;
}
