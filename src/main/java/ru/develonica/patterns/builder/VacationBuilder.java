package ru.develonica.patterns.builder;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class VacationBuilder implements AbstractBuilder {

    private final Planner vacation = new Planner();

    @Override
    public void buildDay(LocalDate date) {
        vacation.addDay(date);
    }

    @Override
    public void addHotel(LocalDate date, String hotel) {
        vacation.addHotel(date, hotel);
    }

    @Override
    public void addReservation(LocalDate date, String reservation) {
        vacation.addReservation(date, reservation);
    }

    @Override
    public void addSpecialEvent(LocalDate date, String event) {
        vacation.addSpecialEvent(date, event);
    }

    @Override
    public void addTickets(LocalDate date, String ticket) {
        vacation.addTickets(date, ticket);
    }

    @Override
    public Planner getVacationPlanner() {
        return vacation;
    }

}
