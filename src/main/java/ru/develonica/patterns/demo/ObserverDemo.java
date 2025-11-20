package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.observer.WeatherData;

@Order(6)
@Component
@RequiredArgsConstructor
public class ObserverDemo implements PatternDemo {

    private final WeatherData weatherData;

    @Override
    public String name() {
        return "Observer";
    }

    @Override
    public void runDemo() throws Exception {
        System.out.println("=== Observer demo start ===");
        weatherData.setMeasurements(26.6f, 65f, 1013f);
        weatherData.setMeasurements(27.2f, 70f, 1012f);
        weatherData.setMeasurements(25.0f, 90f, 1011f);
        System.out.println("=== Observer demo end ===");
    }

}
