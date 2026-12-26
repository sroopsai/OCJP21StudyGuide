package ch04;

import java.time.*;
import java.time.temporal.ChronoUnit;

/**
 * Task 6: Date-Time API Practice
 *
 * Practice syntax for:
 * - LocalDate, LocalTime, LocalDateTime, ZonedDateTime, Instant
 * - now() and of() factory methods
 * - plus*(), minus*(), with*(), atTime(), atZone(), toInstant()
 * - Period vs Duration
 * - ChronoUnit.between() and truncatedTo()
 * - Daylight Saving Time (US/Eastern spring forward)
 */
public class Task6_DateTimePractice {
    public static void main(String[] args) {
        // TODO 1: Create LocalDate (2025-01-20) and LocalTime (05:15).
        //         Combine them into a LocalDateTime using date.atTime(time).

        // TODO 2: Chain minusDays(1), minusHours(10), minusSeconds(30) on that LocalDateTime.
        //         Remember to assign the result because java.time objects are immutable!

        // TODO 3: Create a Period of 1 year, 0 months, 7 days using Period.of(1, 0, 7)
        //         and add it to your LocalDate. Print both the Period and resulting date.

        // TODO 4: Create a Duration of 6 hours and add it to your LocalTime (and LocalDateTime).
        //         Also compute ChronoUnit.MINUTES.between(LocalTime.of(5, 15), LocalTime.of(6, 55)).

        // TODO 5: Truncate LocalTime.of(3, 12, 45) to ChronoUnit.MINUTES and print it.

        // TODO 6: Create ZonedDateTime for 2025-03-09 01:30 in ZoneId.of("US/Eastern") (spring forward).
        //         Add 1 hour, print the before/after times, hours, offsets, and .toInstant().
    }
}
