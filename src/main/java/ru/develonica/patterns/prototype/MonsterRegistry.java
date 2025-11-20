package ru.develonica.patterns.prototype;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Getter
@Component
public class MonsterRegistry {

    private final Map<String, Monster> monsters = new HashMap<>();
    private final Random random = new Random();

    public MonsterRegistry() {
        monsters.put("orc", new WellKnownMonster("Орк"));
        monsters.put("dragon", new WellKnownMonster("Дракон"));
        monsters.put("unknown", new DynamicPlayerGeneratedMonster("Неизвестный зверь", 42));
    }

    public Monster getRandomMonster() {
        Object[] keys = monsters.keySet().toArray();
        String key = (String) keys[random.nextInt(keys.length)];

        Monster prototype = monsters.get(key);
        return prototype.clone();
    }
}
