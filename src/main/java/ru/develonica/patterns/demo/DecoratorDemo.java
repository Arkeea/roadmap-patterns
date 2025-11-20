package ru.develonica.patterns.demo;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.decorator.Beverage;
import ru.develonica.patterns.decorator.Espresso;
import ru.develonica.patterns.decorator.HouseBlend;
import ru.develonica.patterns.decorator.Mocha;
import ru.develonica.patterns.decorator.Whip;

@Order(8)
@Component
public class DecoratorDemo implements PatternDemo {

    @Override
    public String name() {
        return "Decorator";
    }

    @Override
    public void runDemo() {
        System.out.println("=== Decorator pattern demo start ===");

        Beverage beverage1 = new Espresso();
        System.out.printf("%s: %.2f%n",
                beverage1.getDescription(),
                beverage1.cost());

        Beverage beverage2 = new HouseBlend();
        beverage2 = new Mocha(beverage2);
        beverage2 = new Whip(beverage2);

        System.out.printf("%s: %.2f%n",
                beverage2.getDescription(),
                beverage2.cost());

        Beverage beverage3 = new Espresso();
        beverage3 = new Mocha(beverage3);
        beverage3 = new Mocha(beverage3);
        beverage3 = new Whip(beverage3);

        System.out.printf("%s: %.2f%n",
                beverage3.getDescription(),
                beverage3.cost());

        System.out.println("=== Decorator pattern demo end ===");
    }

}
