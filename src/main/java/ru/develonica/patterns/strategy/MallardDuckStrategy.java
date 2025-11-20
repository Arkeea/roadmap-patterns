package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class MallardDuckStrategy extends Duck {

    public MallardDuckStrategy(FlyWithWings flyWithWings,
                               Quack quack) {
        this.flyBehavior = flyWithWings;
        this.quackBehavior = quack;
    }

    @Override
    public void display() {
        System.out.println("Я — дикая утка (MallardDuck)");
    }

}
