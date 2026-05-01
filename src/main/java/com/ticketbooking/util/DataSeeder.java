package com.ticketbooking.util;

import com.ticketbooking.model.Event;
import com.ticketbooking.model.User;
import com.ticketbooking.service.BookingService;

import java.time.LocalDateTime;

public class DataSeeder {

    public static void seed(BookingService service) {
        // ─── Events ────────────────────────────────────────────────────────
        service.addEvent(new Event("EVT001", "Coldplay: Music of the Spheres",
            "Narendra Modi Stadium, Ahmedabad",
            LocalDateTime.of(2025, 11, 22, 19, 0),
            4500.00, 100, "Concert"));

        service.addEvent(new Event("EVT002", "IPL Final 2025",
            "Wankhede Stadium, Mumbai",
            LocalDateTime.of(2025, 5, 25, 19, 30),
            2500.00, 80, "Cricket"));

        service.addEvent(new Event("EVT003", "Dune: Messiah — Premiere",
            "PVR IMAX, Hyderabad",
            LocalDateTime.of(2025, 7, 4, 21, 0),
            600.00, 50, "Movie"));

        service.addEvent(new Event("EVT004", "Stand-Up Night: Zakir Khan",
            "Jawaharlal Nehru Indoor Stadium, Chennai",
            LocalDateTime.of(2025, 9, 13, 18, 30),
            1200.00, 5, "Comedy")); // intentionally low seats for simulation

        service.addEvent(new Event("EVT005", "TechSummit India 2025",
            "Hitex Exhibition Centre, Hyderabad",
            LocalDateTime.of(2025, 10, 18, 9, 0),
            999.00, 200, "Tech Conference"));

        // ─── Users ─────────────────────────────────────────────────────────
        service.registerUser(new User("USR001", "Aarav Mehta",   "aarav@email.com",   "9876543210"));
        service.registerUser(new User("USR002", "Priya Sharma",  "priya@email.com",   "9123456789"));
        service.registerUser(new User("USR003", "Rohan Gupta",   "rohan@email.com",   "9988776655"));
        service.registerUser(new User("USR004", "Sneha Iyer",    "sneha@email.com",   "9911002233"));
        service.registerUser(new User("USR005", "Karan Nair",    "karan@email.com",   "9000111222"));
        service.registerUser(new User("USR006", "Ananya Reddy",  "ananya@email.com",  "8877665544"));
        service.registerUser(new User("USR007", "Vikram Singh",  "vikram@email.com",  "8899001122"));
        service.registerUser(new User("USR008", "Meera Pillai",  "meera@email.com",   "9955443322"));
        service.registerUser(new User("USR009", "Arjun Patel",   "arjun@email.com",   "8811223344"));
        service.registerUser(new User("USR010", "Divya Krishnan","divya@email.com",   "9977334455"));
    }
}