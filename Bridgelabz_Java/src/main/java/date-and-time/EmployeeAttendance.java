/*
 * Program     : Employee Attendance & Working Hours Management
 * Description : Automates daily employee attendance tracking using LocalDate, LocalTime,
 *               Duration, and DateTimeFormatter to detect late arrivals, early exits,
 *               overtime, and net productive shift hours.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class EmployeeAttendance {

    // Official office shift boundaries and standard working hour targets
    private static final LocalTime SHIFT_START = LocalTime.of(9, 30);
    private static final LocalTime SHIFT_END = LocalTime.of(18, 0);
    private static final Duration STANDARD_WORK_HOURS = Duration.ofHours(8);
    private static final Duration STANDARD_LUNCH_BREAK = Duration.ofMinutes(30);

    // Date and time display formatters
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    // Parses a 24-hour HH:mm string into a LocalTime object
    private static LocalTime parseShiftTime(String rawTime) {
        return LocalTime.parse(rawTime.trim(), TIME_FORMAT);
    }

    // Verifies that check-out occurs strictly after check-in on the same day
    private static boolean isValidShiftSpan(LocalTime checkIn, LocalTime checkOut) {
        return checkOut.isAfter(checkIn);
    }

    // Computes total time present at the office between check-in and check-out
    private static Duration computeGrossDuration(LocalTime checkIn, LocalTime checkOut) {
        return Duration.between(checkIn, checkOut);
    }

    // Deducts the lunch break for shifts longer than 5 hours to get net working hours
    private static Duration computeNetWorkDuration(Duration grossDuration) {
        if (grossDuration.toHours() >= 5) {
            return grossDuration.minus(STANDARD_LUNCH_BREAK);
        }
        return grossDuration;
    }

    // Checks whether the employee arrived after the official shift start time
    private static boolean isLateArrival(LocalTime checkIn) {
        return checkIn.isAfter(SHIFT_START);
    }

    // Calculates minutes delayed when an employee arrives late
    private static Duration computeLateDuration(LocalTime checkIn) {
        return isLateArrival(checkIn) ? Duration.between(SHIFT_START, checkIn) : Duration.ZERO;
    }

    // Checks whether the employee left before the official shift end time
    private static boolean isEarlyDeparture(LocalTime checkOut) {
        return checkOut.isBefore(SHIFT_END);
    }

    // Calculates overtime beyond the 8-hour standard workday
    private static Duration computeOvertime(Duration netWorkDuration) {
        if (netWorkDuration.compareTo(STANDARD_WORK_HOURS) > 0) {
            return netWorkDuration.minus(STANDARD_WORK_HOURS);
        }
        return Duration.ZERO;
    }

    // Classifies daily attendance status based on net productive hours
    private static String evaluateAttendanceStatus(Duration netWorkDuration) {
        long minutesWorked = netWorkDuration.toMinutes();
        if (minutesWorked >= STANDARD_WORK_HOURS.toMinutes()) {
            return "FULL DAY";
        } else if (minutesWorked >= 240) {
            return "HALF DAY";
        }
        return "SHORT ATTENDANCE / ABSENT";
    }

    // Formats any Duration as "Xh Ym" for console readability
    private static String formatHoursMinutes(Duration duration) {
        long totalMinutes = Math.max(0, duration.toMinutes());
        long hours = totalMinutes / 60;
        long minutes = totalMinutes % 60;
        return String.format("%dh %02dm", hours, minutes);
    }

    // Prints a detailed daily attendance sheet for an employee
    private static void printAttendanceSummary(
            String employeeId, String employeeName, LocalDate workDate, LocalTime checkIn, LocalTime checkOut) {
        Duration grossDuration = computeGrossDuration(checkIn, checkOut);
        Duration netDuration = computeNetWorkDuration(grossDuration);
        Duration lateBy = computeLateDuration(checkIn);
        Duration overtime = computeOvertime(netDuration);

        System.out.println("\n============= DAILY ATTENDANCE SUMMARY =============");
        System.out.println("Employee         : " + employeeName + " (" + employeeId + ")");
        System.out.println("Work Date        : " + workDate.format(DATE_FORMAT));
        System.out.println("Official Shift   : " + SHIFT_START.format(TIME_FORMAT)
                + " - " + SHIFT_END.format(TIME_FORMAT));
        System.out.println("Check-In Time    : " + checkIn.format(TIME_FORMAT));
        System.out.println("Check-Out Time   : " + checkOut.format(TIME_FORMAT));
        System.out.println("Gross Presence   : " + formatHoursMinutes(grossDuration));
        System.out.println("Net Working Time : " + formatHoursMinutes(netDuration));
        System.out.println("Late Arrival     : "
                + (isLateArrival(checkIn) ? "YES (Late by " + formatHoursMinutes(lateBy) + ")" : "NO"));
        System.out.println("Early Departure  : " + (isEarlyDeparture(checkOut) ? "YES" : "NO"));
        System.out.println("Overtime Logged  : " + formatHoursMinutes(overtime));
        System.out.println("Attendance Status: " + evaluateAttendanceStatus(netDuration));
        System.out.println("====================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDate workDate = LocalDate.now();

        System.out.println("=== Employee Attendance & Working Hours Tracker ===");
        System.out.print("Enter Employee ID (e.g., EMP-204): ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Enter Employee Name: ");
        String employeeName = scanner.nextLine().trim();

        System.out.print("Enter Check-In Time (HH:mm, 24-hour): ");
        String inText = scanner.nextLine().trim();

        System.out.print("Enter Check-Out Time (HH:mm, 24-hour): ");
        String outText = scanner.nextLine().trim();

        try {
            LocalTime checkIn = parseShiftTime(inText);
            LocalTime checkOut = parseShiftTime(outText);

            // Ensure shift boundaries are chronologically consistent
            if (!isValidShiftSpan(checkIn, checkOut)) {
                System.out.println("Error: Check-out time must be later than check-in time.");
            } else {
                printAttendanceSummary(employeeId, employeeName, workDate, checkIn, checkOut);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid time format. Please use 24-hour HH:mm (e.g., 09:45).");
        }

        scanner.close();
    }
}
