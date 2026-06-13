package org.example;

import java.time.Duration;
import java.time.LocalTime;

public class FourWheelerStrategy implements Payment {
    @Override
    public int feeCalculation(LocalTime p ) {
        LocalTime t= p;
        Duration duration = Duration.between(t, LocalTime.now());

        long totalHours = duration.toHours();
        return (int) totalHours*50;
    }
}
