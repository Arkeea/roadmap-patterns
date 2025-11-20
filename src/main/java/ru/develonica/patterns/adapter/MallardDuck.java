package ru.develonica.patterns.adapter;

import org.springframework.stereotype.Component;

@Component
public class MallardDuck implements Duck {

    @Override
    public void quack() {
        System.out.println("Кря-кря");
    }

    @Override
    public void fly() {
        System.out.println("Утка летит далеко");
    }

}

