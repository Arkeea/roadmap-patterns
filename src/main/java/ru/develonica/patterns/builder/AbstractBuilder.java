package ru.develonica.patterns.builder;

import java.time.LocalDate;

public interface AbstractBuilder {

    void buildDay(LocalDate date);

    void addHotel(LocalDate date, String hotel);

    void addReservation(LocalDate date, String reservation);

    void addSpecialEvent(LocalDate date, String event);

    void addTickets(LocalDate date, String ticket);

    Planner getVacationPlanner();

}
