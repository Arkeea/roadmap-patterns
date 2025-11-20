package ru.develonica.patterns.factory;

import org.springframework.stereotype.Component;

@Component
public class NYPizzaStore extends PizzaStore {

    @Override
    protected Pizza createPizza(String type) {

        Pizza pizza = null;
        PizzaIngredientFactory ingredientFactory =
                new NYPizzaIngredientFactory();

        if (type.equals("cheese")) {
            pizza = new CheesePizza(ingredientFactory);
            pizza.name = "New York Style Cheese Pizza";
        }

        return pizza;
    }

}

