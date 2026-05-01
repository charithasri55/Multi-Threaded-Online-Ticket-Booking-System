package com.ticketbooking.util;

import com.ticketbooking.model.Booking;
import com.ticketbooking.model.Event;

import java.util.List;

public class ConsoleDisplay {

    private static final String DIVIDER = "─".repeat(115);
    private static final String HEAVY   = "═".repeat(115);

    public static void printBanner() {
        System.out.println("\n" + HEAVY);
        System.out.println("  ██████╗ ██╗ ██████╗██╗  ██╗███████╗████████╗    ██████╗  ██████╗  ██████╗ ██╗  ██╗██╗███╗   ██╗ ██████╗");
        System.out.println("  ╚══██╔╝██║██╔════╝██║ ██╔╝██╔════╝╚══██╔══╝    ██╔══██╗██╔═══██╗██╔═══██╗██║ ██╔╝██║████╗  ██║██╔════╝");
        System.out.println("    ██╔╝ ██║██║     █████╔╝ █████╗     ██║       ██████╔╝██║   ██║██║   ██║█████╔╝ ██║██╔██╗ ██║██║  ███╗");
        System.out.println("   ██╔╝  ██║██║     ██╔═██╗ ██╔══╝     ██║       ██╔══██╗██║   ██║██║   ██║██╔═██╗ ██║██║╚██╗██║██║   ██║");
        System.out.println("  ██████╗██║╚██████╗██║  ██╗███████╗   ██║       ██████╔╝╚██████╔╝╚██████╔╝██║  ██╗██║██║ ╚████║╚██████╔╝");
        System.out.println("  ╚═════╝╚═╝ ╚═════╝╚═╝  ╚═╝╚══════╝   ╚═╝       ╚═════╝  ╚═════╝  ╚═════╝ ╚═╝  ╚═╝╚═╝╚═╝  ╚═══╝ ╚═════╝");
        System.out.println("\n  Multi-Threaded Online Ticket Booking System  |  Core Java  |  Thread-Safe  |  v1.0");
        System.out.println(HEAVY + "\n");
    }

    public static void printMenu() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│            MAIN MENU                    │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. View All Events                     │");
        System.out.println("│  2. Book Tickets                        │");
        System.out.println("│  3. Cancel Booking                      │");
        System.out.println("│  4. View My Bookings                    │");
        System.out.println("│  5. View Booking Details                │");
        System.out.println("│  6. View All Bookings (Admin)           │");
        System.out.println("│  7. Run Concurrent Booking Simulation   │");
        System.out.println("│  8. System Stats                        │");
        System.out.println("│  0. Exit                                │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.print("  Enter choice: ");
    }

    public static void printEventTable(List<Event> events) {
        System.out.println("\n" + HEAVY);
        System.out.printf("  %-8s  %-30s  %-20s  %-22s  %-12s  %-11s  %-12s%n",
            "EVENT ID", "EVENT NAME", "VENUE", "DATE & TIME", "CATEGORY", "SEATS", "PRICE");
        System.out.println(DIVIDER);
        for (Event e : events) {
            System.out.printf("  %-8s  %-30s  %-20s  %-22s  %-12s  %4d/%-5d  Rs.%-8.2f%n",
                e.getEventId(),
                truncate(e.getName(), 30),
                truncate(e.getVenue(), 20),
                e.getFormattedDateTime(),
                e.getCategory(),
                e.getAvailableSeats(), e.getTotalSeats(),
                e.getPricePerTicket());
        }
        System.out.println(HEAVY);
    }

    public static void printBookingList(List<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("  No bookings found.");
            return;
        }
        System.out.println("\n" + HEAVY);
        System.out.printf("  %-12s  %-20s  %-30s  %-8s  %-12s  %-10s%n",
            "BOOKING ID", "USER", "EVENT", "TICKETS", "AMOUNT", "STATUS");
        System.out.println(DIVIDER);
        for (Booking b : bookings) {
            System.out.printf("  %-12s  %-20s  %-30s  %-8d  Rs.%-9.2f  %-10s%n",
                b.getBookingId(),
                truncate(b.getUser().getName(), 20),
                truncate(b.getEvent().getName(), 30),
                b.getTicketCount(),
                b.getTotalAmount(),
                b.getStatus());
        }
        System.out.println(HEAVY);
    }

    public static void printStats(int events, int users, int bookings) {
        System.out.println("\n┌────────────────────────────────┐");
        System.out.println("│        SYSTEM STATISTICS       │");
        System.out.println("├────────────────────────────────┤");
        System.out.printf( "│  Total Events   : %-12d │%n", events);
        System.out.printf( "│  Total Users    : %-12d │%n", users);
        System.out.printf( "│  Total Bookings : %-12d │%n", bookings);
        System.out.println("└────────────────────────────────┘");
    }

    public static void success(String msg) {
        System.out.println("\n  ✔  " + msg);
    }

    public static void error(String msg) {
        System.out.println("\n  ✖  ERROR: " + msg);
    }

    private static String truncate(String s, int max) {
        return s.length() > max ? s.substring(0, max - 1) + "…" : s;
    }
}