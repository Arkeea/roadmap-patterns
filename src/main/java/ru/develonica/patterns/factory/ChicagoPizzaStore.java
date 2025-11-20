package ru.develonica.patterns.factory;

import org.springframework.stereotype.Component;

@Component
public class ChicagoPizzaStore extends PizzaStore {

    @Override
    protected Pizza createPizza(String type) {

        Pizza pizza = null;
        PizzaIngredientFactory ingredientFactory =
                new ChicagoPizzaIngredientFactory();

        if (type.equals("cheese")) {
            pizza = new CheesePizza(ingredientFactory);
            pizza.name = "Chicago Style Cheese Pizza";
        }

        return pizza;
    }

}
