package com.ticketbooking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    public enum Status { CONFIRMED, CANCELLED }

    private final String bookingId;
    private final User user;
    private final Event event;
    private final int ticketCount;
    private final double totalAmount;
    private final LocalDateTime bookingTime;
    private Status status;

    public Booking(String bookingId, User user, Event event, int ticketCount) {
        this.bookingId = bookingId;
        this.user = user;
        this.event = event;
        this.ticketCount = ticketCount;
        this.totalAmount = ticketCount * event.getPricePerTicket();
        this.bookingTime = LocalDateTime.now();
        this.status = Status.CONFIRMED;
    }

    public void cancel() { this.status = Status.CANCELLED; }

    public String getBookingId()      { return bookingId; }
    public User getUser()             { return user; }
    public Event getEvent()           { return event; }
    public int getTicketCount()       { return ticketCount; }
    public double getTotalAmount()    { return totalAmount; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public Status getStatus()         { return status; }

    public String getFormattedBookingTime() {
        return bookingTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm:ss a"));
    }

    @Override
    public String toString() {
        return String.format(
            "\n╔══════════════════════════════════════════════════╗\n" +
            "║            BOOKING CONFIRMATION                 ║\n" +
            "╠══════════════════════════════════════════════════╣\n" +
            "║  Booking ID   : %-33s║\n" +
            "║  Status       : %-33s║\n" +
            "║  User         : %-33s║\n" +
            "║  Event        : %-33s║\n" +
            "║  Venue        : %-33s║\n" +
            "║  Date & Time  : %-33s║\n" +
            "║  Tickets      : %-33d║\n" +
            "║  Total Amount : Rs. %-29.2f║\n" +
            "║  Booked At    : %-33s║\n" +
            "╚══════════════════════════════════════════════════╝",
            bookingId, status,
            user.getName(), event.getName(),
            event.getVenue(), event.getFormattedDateTime(),
            ticketCount, totalAmount,
            getFormattedBookingTime()
        );
    }
}