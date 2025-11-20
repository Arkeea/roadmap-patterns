package ru.develonica.patterns.prototype;

import lombok.RequiredArgsConstructor;
import lombok.ToString;

@ToString
@RequiredArgsConstructor
public class DynamicPlayerGeneratedMonster implements Monster {

    private final String type;

    private final Integer power;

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
        System.out.println(type + " наносит удар силой " + power);
    }

}