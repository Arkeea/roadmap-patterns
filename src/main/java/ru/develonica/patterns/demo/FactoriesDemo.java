package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.factory.Pizza;
import ru.develonica.patterns.factory.PizzaStore;

@Order(3)
@Component
@RequiredArgsConstructor
public class FactoriesDemo implements PatternDemo{

    private final PizzaStore NYPizzaStore;
    private final PizzaStore chicagoPizzaStore;


    @Override
    public String name() {
        return "Factory Method + Abstract Factory";
    }

    @Override
    public void runDemo() {
        System.out.println("=== Pizza Factory Demo Start ===");

        Pizza pizza1 = NYPizzaStore.orderPizza("cheese");
        System.out.println("NY Store: клиент получил → " + pizza1.getName());

        Pizza pizza2 = chicagoPizzaStore.orderPizza("cheese");
        System.out.println("Chicago Store: клиент получил → " + pizza2.getName());

        System.out.println("=== Pizza Factory Demo End ===");
    }

}
