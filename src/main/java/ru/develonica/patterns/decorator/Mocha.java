package ru.develonica.patterns.decorator;

public class Mocha extends CondimentDecorator {

    private final Beverage beverage;

    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Мокко";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.20;
    }

}