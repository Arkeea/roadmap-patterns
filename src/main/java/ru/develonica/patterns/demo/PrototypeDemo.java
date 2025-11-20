package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.prototype.Monster;
import ru.develonica.patterns.prototype.MonsterMaker;

@Order(4)
@Component
@RequiredArgsConstructor
public class PrototypeDemo implements PatternDemo {

    private final MonsterMaker monsterMaker;


    @Override
    public String name() {
        return "Prototype";
    }

    @Override
    public void runDemo() {
        System.out.println("=== Prototype demo start ===");

        Monster m1 = monsterMaker.makeRandomMonster();
        Monster m2 = monsterMaker.makeRandomMonster();
        Monster m3 = monsterMaker.makeRandomMonster();

        System.out.println("m1 = " + m1);
        m1.attack();

        System.out.println("m2 = " + m2);
        m2.attack();

        System.out.println("m3 = " + m3);
        m3.attack();

        System.out.println("=== Prototype demo end ===");
    }

}
