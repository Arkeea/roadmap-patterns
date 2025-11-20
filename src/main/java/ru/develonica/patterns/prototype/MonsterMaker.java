package ru.develonica.patterns.prototype;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MonsterMaker {

    private final MonsterRegistry registry;

    public Monster makeRandomMonster() {
        return registry.getRandomMonster();
    }

}

