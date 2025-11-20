package ru.develonica.patterns.builder;

import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ToString
public class Planner {

    private final Map<LocalDate, DayPlan> days = new LinkedHashMap<>();

    public void addDay(LocalDate date) {
        days.putIfAbsent(date, new DayPlan(date));
    }

    public void addHotel(LocalDate date, String hotel) {
        getOrCreate(date).setHotel(hotel);
    }

    public void addReservation(LocalDate date, String reservation) {
        getOrCreate(date).reservations.add(reservation);
    }

    public void addSpecialEvent(LocalDate date, String event) {
        getOrCreate(date).specialEvents.add(event);
    }

    public void addTickets(LocalDate date, String ticket) {
        getOrCreate(date).tickets.add(ticket);
    }

    private DayPlan getOrCreate(LocalDate date) {
        return days.computeIfAbsent(date, DayPlan::new);
    }

    @Setter
    @ToString
    private static class DayPlan {

        private final LocalDate date;

        private String hotel;

        private final List<String> reservations = new ArrayList<>();

        private final List<String> specialEvents = new ArrayList<>();

        private final List<String> tickets = new ArrayList<>();

        public DayPlan(LocalDate date) {
            this.date = date;
        }

    }

}
