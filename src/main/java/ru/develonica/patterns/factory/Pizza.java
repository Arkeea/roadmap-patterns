package ru.develonica.patterns.factory;

import lombok.Getter;
import ru.develonica.patterns.factory.ingredient.Cheese;
import ru.develonica.patterns.factory.ingredient.Dough;
import ru.develonica.patterns.factory.ingredient.Sauce;

@Getter
public abstract class Pizza {

    protected String name;

    protected Dough dough;

    protected Sauce sauce;

    protected Cheese cheese;

    public abstract void prepare();

    public void bake() {
        System.out.println("Bake for 25 minutes");
    }

    public void cut() {
        System.out.println("Cutting pizza");
    }

    public void box() {
        System.out.println("Boxing pizza");
    }

}
