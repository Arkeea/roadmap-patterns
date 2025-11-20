package ru.develonica.patterns.prototype;

public interface Monster extends Cloneable {

    Monster clone();

    void attack();

}

