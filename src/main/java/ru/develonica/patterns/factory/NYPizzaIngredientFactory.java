package ru.develonica.patterns.factory;

import org.springframework.stereotype.Component;
import ru.develonica.patterns.factory.ingredient.Cheese;
import ru.develonica.patterns.factory.ingredient.Dough;
import ru.develonica.patterns.factory.ingredient.MarinaraSauce;
import ru.develonica.patterns.factory.ingredient.ReggianoCheese;
import ru.develonica.patterns.factory.ingredient.Sauce;
import ru.develonica.patterns.factory.ingredient.ThinCrustDough;

@Component
public class NYPizzaIngredientFactory implements PizzaIngredientFactory {

    @Override
    public Dough createDough() {
        return new ThinCrustDough();
    }

    @Override
    public Sauce createSauce() {
        return new MarinaraSauce();
    }

    @Override
    public Cheese createCheese() {
        return new ReggianoCheese();
    }

}
