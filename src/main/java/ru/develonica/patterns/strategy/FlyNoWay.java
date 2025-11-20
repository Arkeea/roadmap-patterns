package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class FlyNoWay implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Я не умею летать :(");
    }

}
