package org.example;

import org.springframework.cglib.core.Local;

import java.time.Duration;
import java.time.LocalTime;

public class TwoWheelerStartegy implements Payment{
    @Override
    public int feeCalculation(LocalTime p) {
        LocalTime t= p;
        Duration duration = Duration.between(t, LocalTime.now());

        long totalHours = duration.toHours();
        return (int) totalHours*20;
    }
}
