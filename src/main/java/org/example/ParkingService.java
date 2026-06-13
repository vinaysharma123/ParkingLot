package org.example;

import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.Map;

@Service
public class ParkingService {

    public ParkingSlot findAvailableSlotandParkvehicle(Map<String,ParkingSlot> mp, Vehicle v){
                ParkingSlot p= mp.get("0");
                p.setStatus(true);
                p.setEntryTIme(LocalTime.of(12,0));
                p.setVh(v);
                return  p;
    }

    public Ticket generateTicketAtEntry(ParkingSlot p){
                Ticket t= new Ticket();
                t.setSlot(p);
                t.setTicketno("101");
                return  t;
    }

    public int computeCostAtExit(ParkingSlot p){
                p.setStatus(false); Payment pt=null;
                if(p.getVh().getVehicleType()=="TwoWheeeler"){
                     pt= new TwoWheelerStartegy();
                }
        else if(p.getVh().getVehicleType()=="FourWheeeler"){
            pt= new FourWheelerStrategy();
        }
                return pt.feeCalculation(p.getEntryTIme());
    }
}
