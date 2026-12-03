/*
 * Program     : Event Management & Countdown Calculator
 * Description : Calculates scheduled event dates, remaining countdown intervals, early-bird
 *               deadlines, and weekend classifications from registration dates using
 *               LocalDate, ChronoUnit, and DayOfWeek.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class EventCountdown {

    // Formatter for reading ISO dates and printing human-friendly calendar dates
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy");

    // Early-bird registration closes 14 days before the event date
    private static final int EARLY_BIRD_LEAD_DAYS = 14;

    // Checks whether a given date falls on Saturday or Sunday
    private static boolean isWeekendDate(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    // Computes event date by adding preparation lead days to the registration date
    private static LocalDate calculateEventDate(LocalDate registrationDate, int leadDays) {
        return registrationDate.plusDays(leadDays);
    }

    // Moves a weekend event date forward to the following Monday when weekday-only is requested
    private static LocalDate shiftToNextWeekdayIfNeeded(LocalDate eventDate) {
        if (eventDate.getDayOfWeek() == DayOfWeek.SATURDAY) {
            return eventDate.plusDays(2);
        }
        if (eventDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return eventDate.plusDays(1);
        }
        return eventDate;
    }

    // Calculates total days remaining between two calendar dates
    private static long computeDaysRemaining(LocalDate fromDate, LocalDate targetDate) {
        return ChronoUnit.DAYS.between(fromDate, targetDate);
    }

    // Calculates early-bird cutoff date prior to the event
    private static LocalDate computeEarlyBirdCutoff(LocalDate eventDate) {
        return eventDate.minusDays(EARLY_BIRD_LEAD_DAYS);
    }

    // Classifies countdown urgency into user-friendly status labels
    private static String classifyCountdownStatus(long daysRemaining) {
        if (daysRemaining < 0) {
            return "Event already concluded (" + Math.abs(daysRemaining) + " days ago)";
        } else if (daysRemaining == 0) {
            return "Event is scheduled for TODAY!";
        } else if (daysRemaining <= 7) {
            return "Final countdown week — urgent preparations active";
        } else if (daysRemaining <= 30) {
            return "Approaching soon — within one month";
        }
        return "Advance planning phase";
    }

    // Prints the complete event schedule and countdown breakdown
    private static void printEventPlan(
            String eventTitle, LocalDate registrationDate, LocalDate eventDate, boolean weekdayOnly) {
        LocalDate effectiveDate = weekdayOnly ? shiftToNextWeekdayIfNeeded(eventDate) : eventDate;
        LocalDate today = LocalDate.now();
        long daysFromRegistration = computeDaysRemaining(registrationDate, effectiveDate);
        long daysFromToday = computeDaysRemaining(today, effectiveDate);
        long weeksFromToday = daysFromToday / 7;
        long leftoverDays = daysFromToday % 7;
        LocalDate earlyBirdCutoff = computeEarlyBirdCutoff(effectiveDate);

        System.out.println("\n================ EVENT COUNTDOWN PLAN ================");
        System.out.println("Event Title           : " + eventTitle);
        System.out.println("Registration Date     : " + registrationDate.format(DISPLAY_FORMAT));
        System.out.println("Calculated Event Date : " + eventDate.format(DISPLAY_FORMAT));
        if (!effectiveDate.equals(eventDate)) {
            System.out.println("Adjusted Weekday Date : " + effectiveDate.format(DISPLAY_FORMAT));
        }
        System.out.println("Day Classification    : " + (isWeekendDate(effectiveDate) ? "Weekend" : "Weekday"));
        System.out.println("Lead Window           : " + daysFromRegistration + " days from registration");
        System.out.println("Early-Bird Deadline   : " + earlyBirdCutoff.format(DISPLAY_FORMAT));
        System.out.println("Today's Date          : " + today.format(DISPLAY_FORMAT));

        if (daysFromToday > 0) {
            System.out.printf("Countdown From Today  : %d days (%d weeks, %d days)%n",
                    daysFromToday, weeksFromToday, leftoverDays);
        }
        System.out.println("Current Status        : " + classifyCountdownStatus(daysFromToday));
        System.out.println("======================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Event Management & Countdown Calculator ===");
        System.out.print("Enter Event Title: ");
        String eventTitle = scanner.nextLine().trim();

        System.out.print("Enter Registration Date (yyyy-MM-dd): ");
        String regDateText = scanner.nextLine().trim();

        System.out.print("Enter number of days until event from registration: ");
        int leadDays = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Shift automatically to Monday if event falls on weekend? (yes/no): ");
        boolean weekdayOnly = scanner.nextLine().trim().equalsIgnoreCase("yes");

        try {
            LocalDate registrationDate = LocalDate.parse(regDateText, INPUT_FORMAT);
            if (leadDays < 0) {
                System.out.println("Error: Lead days must be zero or positive.");
            } else {
                LocalDate scheduledDate = calculateEventDate(registrationDate, leadDays);
                printEventPlan(eventTitle, registrationDate, scheduledDate, weekdayOnly);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date format. Please enter the date as yyyy-MM-dd.");
        }

        scanner.close();
    }
}
