package ru.develonica.patterns.decorator;


public class HouseBlend extends Beverage {

    public HouseBlend() {
        description = "Домашняя смесь";
    }

    @Override
    public double cost() {
        return 0.89;
    }

}
