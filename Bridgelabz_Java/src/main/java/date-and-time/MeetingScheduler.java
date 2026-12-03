/*
 * Program     : Corporate Meeting Scheduler & Conflict Detection
 * Description : Manages corporate conference room bookings using LocalDateTime, LocalTime,
 *               Duration, and Comparator, preventing overlapping reservations while
 *               permitting seamless back-to-back sessions and identifying free slots.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MeetingScheduler {

    // Standard corporate business hours for conference rooms
    private static final LocalTime OFFICE_OPEN = LocalTime.of(9, 0);
    private static final LocalTime OFFICE_CLOSE = LocalTime.of(18, 0);

    // Formatters for parsing and printing schedules
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter FULL_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    // Static nested model representing a booked corporate meeting
    static class Meeting {
        private final String meetingId;
        private final String title;
        private final String organizer;
        private final LocalDateTime startTime;
        private final LocalDateTime endTime;

        Meeting(String meetingId, String title, String organizer, LocalDateTime startTime, LocalDateTime endTime) {
            this.meetingId = meetingId;
            this.title = title;
            this.organizer = organizer;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        String getMeetingId() {
            return meetingId;
        }

        String getTitle() {
            return title;
        }

        String getOrganizer() {
            return organizer;
        }

        LocalDateTime getStartTime() {
            return startTime;
        }

        LocalDateTime getEndTime() {
            return endTime;
        }

        Duration getDuration() {
            return Duration.between(startTime, endTime);
        }

        // Two meetings conflict strictly when startA < endB AND startB < endA (touching boundaries allowed)
        boolean conflictsWith(Meeting other) {
            return this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime);
        }

        // Detects whether another meeting starts immediately as this one finishes (or vice versa)
        boolean isBackToBackWith(Meeting other) {
            return this.endTime.equals(other.startTime) || other.endTime.equals(this.startTime);
        }
    }

    // Active room calendar maintained in sorted order
    private final List<Meeting> bookedMeetings = new ArrayList<>();

    // Validates that a meeting has positive duration and fits inside business hours on a single day
    private boolean isWithinBusinessHours(Meeting candidate) {
        if (!candidate.getEndTime().isAfter(candidate.getStartTime())) {
            return false;
        }
        if (!candidate.getStartTime().toLocalDate().equals(candidate.getEndTime().toLocalDate())) {
            return false;
        }
        LocalTime start = candidate.getStartTime().toLocalTime();
        LocalTime end = candidate.getEndTime().toLocalTime();
        return !start.isBefore(OFFICE_OPEN) && !end.isAfter(OFFICE_CLOSE);
    }

    // Searches for the first existing meeting that overlaps with the candidate booking
    private Meeting findConflictingMeeting(Meeting candidate) {
        for (Meeting existing : bookedMeetings) {
            if (existing.conflictsWith(candidate)) {
                return existing;
            }
        }
        return null;
    }

    // Attempts to add a new meeting after checking business hours and conflict rules
    private boolean scheduleMeeting(Meeting candidate) {
        if (!isWithinBusinessHours(candidate)) {
            System.out.println("Rejected [" + candidate.getTitle()
                    + "]: Must stay within business hours (" + OFFICE_OPEN + " - " + OFFICE_CLOSE + ").");
            return false;
        }

        Meeting clash = findConflictingMeeting(candidate);
        if (clash != null) {
            System.out.println("Conflict detected for [" + candidate.getTitle() + "] with existing meeting ["
                    + clash.getTitle() + " | " + clash.getStartTime().format(TIME_FORMAT)
                    + "-" + clash.getEndTime().format(TIME_FORMAT) + "].");
            return false;
        }

        // Note back-to-back scheduling when boundaries align cleanly
        for (Meeting existing : bookedMeetings) {
            if (existing.isBackToBackWith(candidate)) {
                System.out.println("Info: [" + candidate.getTitle() + "] scheduled back-to-back with ["
                        + existing.getTitle() + "].");
                break;
            }
        }

        bookedMeetings.add(candidate);
        bookedMeetings.sort(Comparator.comparing(Meeting::getStartTime));
        System.out.println("Confirmed: [" + candidate.getMeetingId() + "] " + candidate.getTitle()
                + " (" + candidate.getStartTime().format(FULL_FORMAT)
                + " - " + candidate.getEndTime().format(TIME_FORMAT) + ")");
        return true;
    }

    // Calculates total booked minutes across all meetings on a given calendar date
    private Duration computeBookedTimeForDay(LocalDate date) {
        Duration total = Duration.ZERO;
        for (Meeting m : bookedMeetings) {
            if (m.getStartTime().toLocalDate().equals(date)) {
                total = total.plus(m.getDuration());
            }
        }
        return total;
    }

    // Identifies and prints all unbooked time gaps on a given day during business hours
    private void displayFreeSlotsForDay(LocalDate date) {
        List<Meeting> dayMeetings = new ArrayList<>();
        for (Meeting m : bookedMeetings) {
            if (m.getStartTime().toLocalDate().equals(date)) {
                dayMeetings.add(m);
            }
        }
        dayMeetings.sort(Comparator.comparing(Meeting::getStartTime));

        System.out.println("\nFree Conference Room Slots on " + date.format(DATE_FORMAT) + ":");
        LocalTime cursor = OFFICE_OPEN;
        boolean foundSlot = false;

        for (Meeting m : dayMeetings) {
            LocalTime mStart = m.getStartTime().toLocalTime();
            LocalTime mEnd = m.getEndTime().toLocalTime();
            if (cursor.isBefore(mStart)) {
                Duration gap = Duration.between(cursor, mStart);
                System.out.printf("   * %s - %s (%d mins)%n",
                        cursor.format(TIME_FORMAT), mStart.format(TIME_FORMAT), gap.toMinutes());
                foundSlot = true;
            }
            if (mEnd.isAfter(cursor)) {
                cursor = mEnd;
            }
        }

        if (cursor.isBefore(OFFICE_CLOSE)) {
            Duration trailingGap = Duration.between(cursor, OFFICE_CLOSE);
            System.out.printf("   * %s - %s (%d mins)%n",
                    cursor.format(TIME_FORMAT), OFFICE_CLOSE.format(TIME_FORMAT), trailingGap.toMinutes());
            foundSlot = true;
        }

        if (!foundSlot) {
            System.out.println("   (Fully booked for the entire business day)");
        }
    }

    // Prints the sorted daily agenda and utilization summary
    private void displayAgenda(LocalDate date) {
        System.out.println("\n================ CONFERENCE ROOM SCHEDULE (" + date + ") ================");
        int count = 0;
        for (Meeting m : bookedMeetings) {
            if (m.getStartTime().toLocalDate().equals(date)) {
                count++;
                System.out.printf("%d. [%s] %-24s | %s - %s (%d mins) | Host: %s%n",
                        count,
                        m.getMeetingId(),
                        m.getTitle(),
                        m.getStartTime().format(TIME_FORMAT),
                        m.getEndTime().format(TIME_FORMAT),
                        m.getDuration().toMinutes(),
                        m.getOrganizer());
            }
        }
        if (count == 0) {
            System.out.println("No meetings scheduled for this date.");
        }
        Duration totalBooked = computeBookedTimeForDay(date);
        System.out.printf("Total Booked Time: %dh %02dm%n",
                totalBooked.toHours(), totalBooked.toMinutes() % 60);
        displayFreeSlotsForDay(date);
        System.out.println("=========================================================================");
    }

    // Seeds the scheduler with sample morning and afternoon bookings
    private void loadInitialMeetings(LocalDate date) {
        scheduleMeeting(new Meeting(
                "MTG-101", "Sprint Planning", "Neha Kulkarni",
                LocalDateTime.of(date, LocalTime.of(9, 30)),
                LocalDateTime.of(date, LocalTime.of(10, 30))));
        scheduleMeeting(new Meeting(
                "MTG-102", "Architecture Review", "Ashish Srivastava",
                LocalDateTime.of(date, LocalTime.of(10, 30)),
                LocalDateTime.of(date, LocalTime.of(11, 30))));
        scheduleMeeting(new Meeting(
                "MTG-103", "Client Sync", "Sneha Joshi",
                LocalDateTime.of(date, LocalTime.of(14, 0)),
                LocalDateTime.of(date, LocalTime.of(15, 15))));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MeetingScheduler scheduler = new MeetingScheduler();
        LocalDate targetDate = LocalDate.of(2026, 10, 22);

        System.out.println("=== Corporate Meeting Scheduler & Conflict Detector ===");
        System.out.println("Loading existing bookings for " + targetDate + "...\n");
        scheduler.loadInitialMeetings(targetDate);

        System.out.print("\nHow many new meetings would you like to request? ");
        int requests = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= requests; i++) {
            System.out.println("\n--- Booking Request #" + i + " ---");
            System.out.print("Meeting Title: ");
            String title = scanner.nextLine().trim();

            System.out.print("Organizer Name: ");
            String organizer = scanner.nextLine().trim();

            System.out.print("Start Time (HH:mm): ");
            String startText = scanner.nextLine().trim();

            System.out.print("Duration in minutes: ");
            long durationMinutes = Long.parseLong(scanner.nextLine().trim());

            try {
                LocalTime startTime = LocalTime.parse(startText, TIME_FORMAT);
                LocalDateTime startDateTime = LocalDateTime.of(targetDate, startTime);
                LocalDateTime endDateTime = startDateTime.plusMinutes(durationMinutes);

                Meeting request = new Meeting(
                        "MTG-" + (200 + i), title, organizer, startDateTime, endDateTime);
                scheduler.scheduleMeeting(request);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid time format. Please use HH:mm (24-hour).");
            }
        }

        scheduler.displayAgenda(targetDate);
        scanner.close();
    }
}
