package com.ticketbooking.service;

import com.ticketbooking.exception.*;
import com.ticketbooking.model.*;
import com.ticketbooking.util.IdGenerator;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Core booking service with thread-safe operations.
 * Uses ConcurrentHashMap for fast concurrent reads and
 * synchronized blocks for critical booking/cancellation sections.
 */
public class BookingService {

    // Thread-safe maps for concurrent access
    private final ConcurrentHashMap<String, Event>   eventMap   = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, User>    userMap    = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Booking> bookingMap = new ConcurrentHashMap<>();

    // Per-event locks to allow concurrent booking on DIFFERENT events
    private final ConcurrentHashMap<String, Object> eventLocks = new ConcurrentHashMap<>();

    // ─── Event Management ────────────────────────────────────────────────────

    public void addEvent(Event event) {
        eventMap.put(event.getEventId(), event);
        eventLocks.put(event.getEventId(), new Object());
    }

    public Event getEvent(String eventId) throws InvalidTicketIdException {
        Event event = eventMap.get(eventId);
        if (event == null) throw new InvalidTicketIdException(eventId);
        return event;
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(eventMap.values());
    }

    // ─── User Management ─────────────────────────────────────────────────────

    public void registerUser(User user) {
        userMap.put(user.getUserId(), user);
    }

    public User getUser(String userId) throws InvalidUserInputException {
        User user = userMap.get(userId);
        if (user == null) throw new InvalidUserInputException("User not found with ID: " + userId);
        return user;
    }

    // ─── Core Booking Logic ──────────────────────────────────────────────────

    /**
     * Books tickets for a user. Synchronized per event to prevent race conditions.
     * Multiple threads can book DIFFERENT events simultaneously, but only one thread
     * can book the SAME event at a time, preventing overbooking.
     */
    public Booking bookTickets(String userId, String eventId, int count)
            throws InvalidUserInputException, InvalidTicketIdException,
                   InsufficientTicketsException {

        // Validate inputs first (before entering critical section)
        if (count <= 0)
            throw new InvalidUserInputException("Ticket count must be at least 1. Provided: " + count);
        if (count > 10)
            throw new InvalidUserInputException("Cannot book more than 10 tickets at once. Requested: " + count);

        User  user  = getUser(userId);
        Event event = getEvent(eventId);

        // Per-event lock: allows concurrent booking on different events
        Object lock = eventLocks.get(eventId);

        synchronized (lock) {
            int available = event.getAvailableSeats();
            if (available < count)
                throw new InsufficientTicketsException(count, available);

            // Reserve seats atomically
            boolean reserved = event.reserveSeats(count);
            if (!reserved)
                throw new InsufficientTicketsException(count, event.getAvailableSeats());

            String bookingId = IdGenerator.generateBookingId();
            Booking booking  = new Booking(bookingId, user, event, count);
            bookingMap.put(bookingId, booking);

            System.out.printf("[Thread: %-20s] ✔ Booking %s confirmed for %s — %d ticket(s) for '%s'%n",
                Thread.currentThread().getName(), bookingId, user.getName(), count, event.getName());

            return booking;
        }
    }

    // ─── Cancellation ────────────────────────────────────────────────────────

    public Booking cancelBooking(String bookingId)
            throws BookingNotFoundException, InvalidUserInputException {

        Booking booking = bookingMap.get(bookingId);
        if (booking == null) throw new BookingNotFoundException(bookingId);

        if (booking.getStatus() == Booking.Status.CANCELLED)
            throw new InvalidUserInputException("Booking " + bookingId + " is already cancelled.");

        Event event = booking.getEvent();
        Object lock = eventLocks.get(event.getEventId());

        synchronized (lock) {
            booking.cancel();
            event.releaseSeats(booking.getTicketCount());
        }

        System.out.printf("[Thread: %-20s] ✖ Booking %s cancelled — %d ticket(s) released for '%s'%n",
            Thread.currentThread().getName(), bookingId,
            booking.getTicketCount(), event.getName());

        return booking;
    }

    // ─── Queries ─────────────────────────────────────────────────────────────

    public List<Booking> getBookingsByUser(String userId) throws InvalidUserInputException {
        getUser(userId); // validate
        return bookingMap.values().stream()
            .filter(b -> b.getUser().getUserId().equals(userId))
            .collect(Collectors.toList());
    }

    public Booking getBooking(String bookingId) throws BookingNotFoundException {
        Booking b = bookingMap.get(bookingId);
        if (b == null) throw new BookingNotFoundException(bookingId);
        return b;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookingMap.values());
    }

    public int getTotalBookings()  { return bookingMap.size(); }
    public int getTotalEvents()    { return eventMap.size(); }
    public int getTotalUsers()     { return userMap.size(); }
}