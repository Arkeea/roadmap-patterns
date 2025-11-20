package ru.develonica.patterns;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import ru.develonica.patterns.demo.PatternDemo;

import java.util.List;

@Configuration
public class DemoStarter {

    @Bean
    @Order(0)
    public CommandLineRunner allPatternsRunner(List<PatternDemo> demos) {
        return args -> {
            System.out.println("=== PATTERNS DEMO START ===\n");

            for (PatternDemo demo : demos) {
                System.out.println(">>> Running: " + demo.name());
                demo.runDemo();
                System.out.println();
            }

            System.out.println("=== PATTERNS DEMO END ===");
        };
    }

}
