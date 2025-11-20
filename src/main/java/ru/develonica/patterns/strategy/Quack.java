package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class Quack implements QuackBehavior {

    @Override
    public void quack() {
        System.out.println("Кря-кря!");
    }

}
