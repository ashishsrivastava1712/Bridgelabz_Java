/*
 * Program     : Movie Ticket Booking & End-Time Calculator
 * Description : Calculates cinema show end timestamps, trailer and intermission buffers,
 *               next-day rollover detection, and theater turnaround times using LocalDate,
 *               LocalTime, LocalDateTime, and Duration.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MovieTicketBooking {

    // Standard cinema pre-show ads, intermission, and post-show cleaning buffers
    private static final Duration PRE_SHOW_TRAILERS = Duration.ofMinutes(12);
    private static final Duration INTERMISSION_BREAK = Duration.ofMinutes(15);
    private static final Duration HALL_CLEANING_BUFFER = Duration.ofMinutes(20);

    // Formatters for input parsing and printed ticket details
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter TICKET_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");

    // Combines show date and show start time into a unified LocalDateTime
    private static LocalDateTime buildShowStart(LocalDate showDate, LocalTime showTime) {
        return LocalDateTime.of(showDate, showTime);
    }

    // Computes total auditorium occupancy time including trailers and optional intermission
    private static Duration computeTotalExperienceDuration(int runtimeMinutes, boolean hasIntermission) {
        Duration total = Duration.ofMinutes(runtimeMinutes).plus(PRE_SHOW_TRAILERS);
        if (hasIntermission) {
            total = total.plus(INTERMISSION_BREAK);
        }
        return total;
    }

    // Calculates exact show finish timestamp, automatically handling midnight date rollovers
    private static LocalDateTime computeShowEnd(LocalDateTime showStart, Duration totalDuration) {
        return showStart.plus(totalDuration);
    }

    // Calculates earliest time the next screening can begin after cleaning turnaround
    private static LocalDateTime computeNextAvailableShowtime(LocalDateTime showEnd) {
        return showEnd.plus(HALL_CLEANING_BUFFER);
    }

    // Checks whether the screening extends past midnight onto the following calendar day
    private static boolean crossesMidnight(LocalDateTime showStart, LocalDateTime showEnd) {
        return !showStart.toLocalDate().equals(showEnd.toLocalDate());
    }

    // Classifies the show slot label based on the starting hour
    private static String classifyShowSlot(LocalTime startTime) {
        int hour = startTime.getHour();
        if (hour < 12) {
            return "Morning Show";
        } else if (hour < 16) {
            return "Matinee Show";
        } else if (hour < 20) {
            return "Evening Prime Show";
        }
        return "Late-Night Show";
    }

    // Computes estimated intermission start timestamp near the midpoint of the film
    private static LocalDateTime computeIntermissionStart(LocalDateTime showStart, int runtimeMinutes) {
        return showStart.plus(PRE_SHOW_TRAILERS).plusMinutes(runtimeMinutes / 2L);
    }

    // Prints a clean cinema ticket confirmation with all computed timestamps
    private static void printBookingConfirmation(
            String movieTitle,
            int seatCount,
            LocalDateTime showStart,
            int runtimeMinutes,
            boolean hasIntermission) {

        Duration totalDuration = computeTotalExperienceDuration(runtimeMinutes, hasIntermission);
        LocalDateTime showEnd = computeShowEnd(showStart, totalDuration);
        LocalDateTime nextSlot = computeNextAvailableShowtime(showEnd);
        boolean nextDayEnd = crossesMidnight(showStart, showEnd);

        System.out.println("\n================ CINEMA TICKET CONFIRMATION ================");
        System.out.println("Movie Title         : " + movieTitle);
        System.out.println("Tickets Booked      : " + seatCount);
        System.out.println("Show Category       : " + classifyShowSlot(showStart.toLocalTime()));
        System.out.println("Show Starts         : " + showStart.format(TICKET_FORMAT));
        System.out.println("Movie Runtime       : " + runtimeMinutes + " mins (+"
                + PRE_SHOW_TRAILERS.toMinutes() + "m trailers"
                + (hasIntermission ? ", +" + INTERMISSION_BREAK.toMinutes() + "m intermission)" : ")"));

        if (hasIntermission) {
            LocalDateTime intermissionAt = computeIntermissionStart(showStart, runtimeMinutes);
            System.out.println("Est. Intermission   : " + intermissionAt.format(TICKET_FORMAT));
        }

        System.out.println("Show Ends           : " + showEnd.format(TICKET_FORMAT)
                + (nextDayEnd ? "  [NEXT DAY]" : ""));
        System.out.printf("Total Hall Duration : %dh %02dm%n",
                totalDuration.toHours(), totalDuration.toMinutes() % 60);
        System.out.println("Hall Ready For Next : " + nextSlot.format(TICKET_FORMAT));
        System.out.println("============================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Movie Ticket Booking & Show End-Time Calculator ===");
        System.out.print("Enter Movie Title: ");
        String movieTitle = scanner.nextLine().trim();

        System.out.print("Enter Number of Tickets: ");
        int seatCount = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter Show Date (yyyy-MM-dd): ");
        String dateText = scanner.nextLine().trim();

        System.out.print("Enter Show Start Time (HH:mm, 24-hour): ");
        String timeText = scanner.nextLine().trim();

        System.out.print("Enter Movie Runtime in minutes: ");
        int runtimeMinutes = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Include 15-minute intermission break? (yes/no): ");
        boolean hasIntermission = scanner.nextLine().trim().equalsIgnoreCase("yes");

        try {
            LocalDate showDate = LocalDate.parse(dateText, DATE_FORMAT);
            LocalTime showTime = LocalTime.parse(timeText, TIME_FORMAT);

            if (runtimeMinutes <= 0 || seatCount <= 0) {
                System.out.println("Error: Runtime and ticket count must be positive numbers.");
            } else {
                LocalDateTime showStart = buildShowStart(showDate, showTime);
                printBookingConfirmation(movieTitle, seatCount, showStart, runtimeMinutes, hasIntermission);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date or time format. Expected yyyy-MM-dd and HH:mm.");
        }

        scanner.close();
    }
}
