package org.example;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotSystem {
    Map<String,ParkingSlot> mp;
    @Autowired
    ParkingService ps;
    public ParkingLotSystem(){
        mp= new HashMap<String,ParkingSlot>();
    }
    public ParkingSlot findAvailableSlotandParkvehicle(Vehicle v){
           return  ps.findAvailableSlotandParkvehicle(mp,v);
    }

}
