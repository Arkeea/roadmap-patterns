package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.adapter.Duck;

@Order(5)
@Component
@RequiredArgsConstructor
public class AdapterDemo implements PatternDemo {

    private final Duck mallardDuck;
    private final Duck turkeyAdapter;


    @Override
    public String name() {
        return "Adapter";
    }

    @Override
    public void runDemo() throws Exception {
        System.out.println("=== Adapter pattern demo start ===");

        System.out.println("Обычная утка:");
        testDuck(mallardDuck);

        System.out.println();
        System.out.println("Индейка, адаптированная под утку:");
        testDuck(turkeyAdapter);

        System.out.println("=== Adapter pattern demo end ===");
    }

    private void testDuck(Duck duck) {
        duck.quack();
        duck.fly();
    }

}
