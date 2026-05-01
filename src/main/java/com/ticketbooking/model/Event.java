package com.ticketbooking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private final String eventId;
    private final String name;
    private final String venue;
    private final LocalDateTime dateTime;
    private final double pricePerTicket;
    private int totalSeats;
    private int availableSeats;
    private final String category;

    public Event(String eventId, String name, String venue,
                 LocalDateTime dateTime, double pricePerTicket,
                 int totalSeats, String category) {
        this.eventId = eventId;
        this.name = name;
        this.venue = venue;
        this.dateTime = dateTime;
        this.pricePerTicket = pricePerTicket;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.category = category;
    }

    public synchronized boolean reserveSeats(int count) {
        if (availableSeats >= count) {
            availableSeats -= count;
            return true;
        }
        return false;
    }

    public synchronized void releaseSeats(int count) {
        availableSeats = Math.min(totalSeats, availableSeats + count);
    }

    public String getEventId()        { return eventId; }
    public String getName()           { return name; }
    public String getVenue()          { return venue; }
    public LocalDateTime getDateTime(){ return dateTime; }
    public double getPricePerTicket() { return pricePerTicket; }
    public int getTotalSeats()        { return totalSeats; }
    public synchronized int getAvailableSeats() { return availableSeats; }
    public String getCategory()       { return category; }

    public String getFormattedDateTime() {
        return dateTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
    }

    @Override
    public String toString() {
        return String.format(
            "| %-8s | %-30s | %-20s | %-22s | %-10s | %5d/%-5d | Rs.%-8.2f |",
            eventId, name, venue, getFormattedDateTime(),
            category, availableSeats, totalSeats, pricePerTicket
        );
    }
}