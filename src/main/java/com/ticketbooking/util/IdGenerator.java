package com.ticketbooking.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
    private static final AtomicInteger bookingCounter = new AtomicInteger(1000);
    private static final AtomicInteger userCounter    = new AtomicInteger(100);

    public static String generateBookingId() {
        return "BKG-" + bookingCounter.incrementAndGet();
    }

    public static String generateUserId() {
        return "USR-" + userCounter.incrementAndGet();
    }
}