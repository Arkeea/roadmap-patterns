package ru.develonica.patterns.decorator;


public class Whip extends CondimentDecorator {

    private final Beverage beverage;

    public Whip(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Взбитые сливки";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.10;
    }

}
