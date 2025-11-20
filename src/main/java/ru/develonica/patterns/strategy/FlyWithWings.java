package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class FlyWithWings implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Я лечу с помощью крыльев!");
    }

}
