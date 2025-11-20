package ru.develonica.patterns.demo;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.singleton.SingletonFirstVersion;
import ru.develonica.patterns.singleton.SingletonSecondVersion;
import ru.develonica.patterns.singleton.SingletonTester;

@Order(1)
@Component
public class SingletonDemo implements PatternDemo {

    @Override
    public String name() {
        return "Singleton";
    }

    @Override
    public void runDemo() throws Exception {
        System.out.println("=== Singleton demo start ===");

        SingletonTester.testSingleton(
                "First Singleton",
                SingletonFirstVersion::getInstance
        );

        SingletonTester.testSingleton(
                "Second Singleton",
                SingletonSecondVersion::getInstance
        );

        System.out.println("=== Singleton demo end ===\n");
    }

}
