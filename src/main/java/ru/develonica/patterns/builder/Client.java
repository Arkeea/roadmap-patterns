package ru.develonica.patterns.builder;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class Client {

    public Planner constructPlanner(AbstractBuilder builder) {
        LocalDate date = LocalDate.now();

        builder.buildDay(date);
        builder.addHotel(date, "Grand Facadian");
        builder.addTickets(date, "Patterns on Ice");
        builder.addSpecialEvent(date, "Night city tour");
        builder.addReservation(date, "Table for two at 19:00");

        return builder.getVacationPlanner();
    }

}
