package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.builder.Client;
import ru.develonica.patterns.builder.VacationBuilder;

@Order(2)
@Component
@RequiredArgsConstructor
public class BuilderDemo implements PatternDemo {

    private final Client vacationClient;
    private final VacationBuilder vacationBuilder;

    @Override
    public String name() {
        return "Builder";
    }

    @Override
    public void runDemo() {
        System.out.println("=== Vacation Builder Demo Start ===");

        var planner = vacationClient.constructPlanner(vacationBuilder);

        System.out.println(planner);

        System.out.println("=== Vacation Builder Demo End ===");
    }

}
