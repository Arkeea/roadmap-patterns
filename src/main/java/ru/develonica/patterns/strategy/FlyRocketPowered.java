package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class FlyRocketPowered implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Я лечу на ракете!");
    }

}
