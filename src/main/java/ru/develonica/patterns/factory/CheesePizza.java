package ru.develonica.patterns.factory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CheesePizza extends Pizza {

    private final PizzaIngredientFactory factory;

    @Override
    public void prepare() {
        System.out.println("Preparing " + name);
        this.dough = factory.createDough();
        sauce = factory.createSauce();
        cheese = factory.createCheese();
    }

}

