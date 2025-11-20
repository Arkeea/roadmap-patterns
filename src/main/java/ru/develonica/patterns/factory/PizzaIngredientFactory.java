package ru.develonica.patterns.factory;

import ru.develonica.patterns.factory.ingredient.Cheese;
import ru.develonica.patterns.factory.ingredient.Dough;
import ru.develonica.patterns.factory.ingredient.Sauce;

public interface PizzaIngredientFactory {

    Dough createDough();

    Sauce createSauce();

    Cheese createCheese();

}
