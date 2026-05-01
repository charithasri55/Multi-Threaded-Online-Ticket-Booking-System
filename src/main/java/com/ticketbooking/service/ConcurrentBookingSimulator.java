package com.ticketbooking.service;

import com.ticketbooking.exception.*;
import com.ticketbooking.model.Booking;

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * Simulates multiple users concurrently trying to book the same event.
 * Demonstrates thread safety: only totalSeats tickets should be booked total.
 */
public class ConcurrentBookingSimulator {

    private final BookingService bookingService;

    // Atomic counters for thread-safe result tracking
    private final AtomicInteger successCount = new AtomicInteger(0);
    private final AtomicInteger failureCount = new AtomicInteger(0);

    public ConcurrentBookingSimulator(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /**
     * Launches 'threadCount' concurrent booking attempts for the same event.
     * Each thread represents a different user requesting 'ticketsPerUser' tickets.
     */
    public void simulate(String eventId, String[] userIds, int ticketsPerUser)
            throws InterruptedException {

        int threadCount = userIds.length;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1); // ensures all threads start together
        CountDownLatch doneLatch  = new CountDownLatch(threadCount);

        successCount.set(0);
        failureCount.set(0);

        System.out.println("\n" + "═".repeat(65));
        System.out.printf("  CONCURRENT SIMULATION: %d threads → Event [%s]%n", threadCount, eventId);
        System.out.println("═".repeat(65));

        for (String userId : userIds) {
            executor.submit(() -> {
                try {
                    startLatch.await(); // wait for all threads to be ready
                    @SuppressWarnings("unused")
					Booking b = bookingService.bookTickets(userId, eventId, ticketsPerUser);
                    successCount.incrementAndGet();
                } catch (InsufficientTicketsException e) {
                    System.out.printf("[Thread: %-20s] ✖ FAILED — %s%n",
                        Thread.currentThread().getName(), e.getMessage());
                    failureCount.incrementAndGet();
                } catch (Exception e) {
                    System.out.printf("[Thread: %-20s] ✖ ERROR  — %s%n",
                        Thread.currentThread().getName(), e.getMessage());
                    failureCount.incrementAndGet();
                } finally {
                    doneLatch.countDown();
                }
            });
        }

        startLatch.countDown(); // fire all threads simultaneously
        doneLatch.await();      // wait for all to finish
        executor.shutdown();

        System.out.println("═".repeat(65));
        System.out.printf("  Simulation complete — Successful: %d | Failed: %d%n",
            successCount.get(), failureCount.get());
        System.out.println("═".repeat(65) + "\n");
    }

    public int getSuccessCount() { return successCount.get(); }
    public int getFailureCount() { return failureCount.get(); }
}