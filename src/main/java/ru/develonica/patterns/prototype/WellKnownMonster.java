package ru.develonica.patterns.prototype;

import lombok.RequiredArgsConstructor;
import lombok.ToString;

@ToString
@RequiredArgsConstructor
public class WellKnownMonster implements Monster {

    private final String name;

    @Override
    public Monster clone() {
        try {
            return (Monster) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported", e);
        }
    }

    @Override
    public void attack() {
        System.out.println(name + " атакует мощным ударом!");
    }

}

