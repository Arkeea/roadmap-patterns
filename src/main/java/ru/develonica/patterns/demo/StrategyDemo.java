package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.strategy.FlyRocketPowered;
import ru.develonica.patterns.strategy.MallardDuckStrategy;
import ru.develonica.patterns.strategy.ModelDuckStrategy;

@Order(7)
@Component
@RequiredArgsConstructor
public class StrategyDemo implements PatternDemo {

    private final ModelDuckStrategy modelDuck;
    private final MallardDuckStrategy mallardDuck;
    private final FlyRocketPowered flyRocketPowered;

    @Override
    public String name() {
        return "Strategy";
    }

    @Override
    public void runDemo() throws Exception {
        System.out.println("=== Strategy pattern demo start ===");

        System.out.println("\nMallardDuck:");
        mallardDuck.display();
        mallardDuck.swim();
        mallardDuck.performQuack();
        mallardDuck.performFly();

        System.out.println("\nModelDuck (до смены поведения):");
        modelDuck.display();
        modelDuck.swim();
        modelDuck.performQuack();
        modelDuck.performFly();

        System.out.println("\nModelDuck получает ракету:");
        modelDuck.setFlyBehavior(flyRocketPowered);
        modelDuck.performFly();

        System.out.println("\n=== Strategy pattern demo end ===");
    }

}
