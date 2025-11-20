package ru.develonica.patterns.adapter;

import org.springframework.stereotype.Component;

@Component
public class WildTurkey implements Turkey {

    @Override
    public void gobble() {
        System.out.println("Буль-буль-буль");
    }

    @Override
    public void fly() {
        System.out.println("Индейка летит недалеко");
    }

}

