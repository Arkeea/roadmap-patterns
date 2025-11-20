package ru.develonica.patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class ModelDuckStrategy extends Duck {

    public ModelDuckStrategy(FlyNoWay flyNoWay,
                     MuteQuack muteQuack) {
        this.flyBehavior = flyNoWay;
        this.quackBehavior = muteQuack;
    }

    @Override
    public void display() {
        System.out.println("Я — модель утки (ModelDuck)");
    }

}
