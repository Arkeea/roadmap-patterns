package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class MuteQuack implements QuackBehavior {

    @Override
    public void quack() {
        System.out.println("<< тишина >>");
    }

}
