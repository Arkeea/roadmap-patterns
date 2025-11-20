package ru.develonica.patterns.factory;

import org.springframework.stereotype.Component;
import ru.develonica.patterns.factory.ingredient.Cheese;
import ru.develonica.patterns.factory.ingredient.Dough;
import ru.develonica.patterns.factory.ingredient.MozzarellaCheese;
import ru.develonica.patterns.factory.ingredient.PlumTomatoSauce;
import ru.develonica.patterns.factory.ingredient.Sauce;
import ru.develonica.patterns.factory.ingredient.ThickCrustDough;

@Component
public class ChicagoPizzaIngredientFactory implements PizzaIngredientFactory {

    @Override
    public Dough createDough() {
        return new ThickCrustDough();
    }

    @Override
    public Sauce createSauce() {
        return new PlumTomatoSauce();
    }

    @Override
    public Cheese createCheese() {
        return new MozzarellaCheese();
    }

}

