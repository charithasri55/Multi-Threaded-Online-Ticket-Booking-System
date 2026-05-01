package com.ticketbooking;

import com.ticketbooking.exception.*;
import com.ticketbooking.model.Booking;
import com.ticketbooking.model.Event;
import com.ticketbooking.service.BookingService;
import com.ticketbooking.service.ConcurrentBookingSimulator;
import com.ticketbooking.util.ConsoleDisplay;
import com.ticketbooking.util.DataSeeder;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the Multi-Threaded Ticket Booking System.
 *
 * Demonstrates:
 *  - Core Java OOP (models, services, utilities)
 *  - Multithreading with proper synchronization (no race conditions)
 *  - Custom exceptions for all failure scenarios
 *  - Collections: ConcurrentHashMap, ArrayList, streams
 */
public class TicketBookingApp {

    private static final BookingService           service   = new BookingService();
    private static final ConcurrentBookingSimulator simulator = new ConcurrentBookingSimulator(service);
    private static final Scanner                  scanner   = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        ConsoleDisplay.printBanner();
        DataSeeder.seed(service);
        ConsoleDisplay.success("System initialized with " + service.getTotalEvents() +
            " events and " + service.getTotalUsers() + " users.");

        boolean running = true;
        while (running) {
            ConsoleDisplay.printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> viewEvents();
                case "2" -> bookTickets();
                case "3" -> cancelBooking();
                case "4" -> viewUserBookings();
                case "5" -> viewBookingDetails();
                case "6" -> viewAllBookings();
                case "7" -> runSimulation();
                case "8" -> ConsoleDisplay.printStats(
                                service.getTotalEvents(),
                                service.getTotalUsers(),
                                service.getTotalBookings());
                case "0" -> {
                    ConsoleDisplay.success("Thank you for using Ticket Booking System. Goodbye!");
                    running = false;
                }
                default  -> ConsoleDisplay.error("Invalid option. Please enter 0-8.");
            }
        }
        scanner.close();
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void viewEvents() {
        List<Event> events = service.getAllEvents();
        ConsoleDisplay.printEventTable(events);
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void bookTickets() {
        try {
            System.out.print("\n  Enter User ID (e.g. USR001): ");
            String userId = scanner.nextLine().trim();
            if (userId.isEmpty()) throw new InvalidUserInputException("User ID cannot be empty.");

            viewEvents();

            System.out.print("  Enter Event ID (e.g. EVT001): ");
            String eventId = scanner.nextLine().trim();
            if (eventId.isEmpty()) throw new InvalidTicketIdException("(empty)");

            System.out.print("  Number of tickets (1-10): ");
            String countStr = scanner.nextLine().trim();
            int count;
            try {
                count = Integer.parseInt(countStr);
            } catch (NumberFormatException e) {
                throw new InvalidUserInputException("Ticket count must be a valid number. Got: '" + countStr + "'");
            }

            Booking booking = service.bookTickets(userId, eventId, count);
            System.out.println(booking);

        } catch (InvalidUserInputException | InvalidTicketIdException |
                 InsufficientTicketsException e) {
            ConsoleDisplay.error(e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void cancelBooking() {
        try {
            System.out.print("\n  Enter Booking ID to cancel (e.g. BKG-1001): ");
            String bookingId = scanner.nextLine().trim();
            if (bookingId.isEmpty())
                throw new InvalidUserInputException("Booking ID cannot be empty.");

            Booking booking = service.cancelBooking(bookingId);
            ConsoleDisplay.success("Booking " + bookingId + " has been cancelled. " +
                booking.getTicketCount() + " seat(s) released back to '" +
                booking.getEvent().getName() + "'.");

        } catch (BookingNotFoundException | InvalidUserInputException e) {
            ConsoleDisplay.error(e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void viewUserBookings() {
        try {
            System.out.print("\n  Enter User ID: ");
            String userId = scanner.nextLine().trim();
            if (userId.isEmpty())
                throw new InvalidUserInputException("User ID cannot be empty.");

            List<Booking> bookings = service.getBookingsByUser(userId);
            System.out.println("\n  Bookings for user: " + userId);
            ConsoleDisplay.printBookingList(bookings);

        } catch (InvalidUserInputException e) {
            ConsoleDisplay.error(e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void viewBookingDetails() {
        try {
            System.out.print("\n  Enter Booking ID: ");
            String bookingId = scanner.nextLine().trim();
            if (bookingId.isEmpty())
                throw new BookingNotFoundException("(empty)");

            Booking booking = service.getBooking(bookingId);
            System.out.println(booking);

        } catch (BookingNotFoundException e) {
            ConsoleDisplay.error(e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────────

    private static void viewAllBookings() {
        List<Booking> bookings = service.getAllBookings();
        System.out.println("\n  All Bookings (" + bookings.size() + " total):");
        ConsoleDisplay.printBookingList(bookings);
    }

    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Launches concurrent booking simulation:
     * 10 users simultaneously try to book EVT004 (only 5 seats available).
     * Only 5 should succeed; the rest get InsufficientTicketsException.
     */
    private static void runSimulation() throws InterruptedException {
        System.out.println("\n  Running simulation: 10 users competing for 5 remaining seats on EVT004...");
        System.out.println("  Each user requests 1 ticket. Expected: 5 succeed, 5 fail.\n");

        String[] userIds = {
            "USR001","USR002","USR003","USR004","USR005",
            "USR006","USR007","USR008","USR009","USR010"
        };

        // Reset EVT004 availability for a clean demo
        try {
            service.getEvent("EVT004"); // validate exists
        } catch (InvalidTicketIdException e) {
            ConsoleDisplay.error("Simulation event EVT004 not found.");
            return;
        }

        simulator.simulate("EVT004", userIds, 1);

        System.out.println("  Post-simulation EVT004 seat check:");
        try {
            Event e = service.getEvent("EVT004");
            System.out.printf("  Available: %d / %d%n", e.getAvailableSeats(), e.getTotalSeats());
        } catch (InvalidTicketIdException ex) { /* already checked */ }
    }
}