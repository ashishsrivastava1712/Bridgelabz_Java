/*
 * Program     : Employee Leave Management & Holiday Calculator
 * Description : Calculates chargeable employee leave days over a requested date range by
 *               filtering out weekends and configured company public holidays using
 *               LocalDate, DayOfWeek, Set, and List collections.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class LeaveManagement {

    // Date formatters for user input and detailed breakdown output
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy (EEE)");

    // Default annual paid leave quota for an employee
    private static final int DEFAULT_LEAVE_BALANCE = 18;

    // Loads standard company public holidays for 2026 into a date-to-name lookup map
    private static Map<LocalDate, String> buildHolidayCalendar() {
        Map<LocalDate, String> holidays = new HashMap<>();
        holidays.put(LocalDate.of(2026, 1, 1), "New Year's Day");
        holidays.put(LocalDate.of(2026, 1, 26), "Republic Day");
        holidays.put(LocalDate.of(2026, 3, 4), "Holi");
        holidays.put(LocalDate.of(2026, 5, 1), "Labour Day");
        holidays.put(LocalDate.of(2026, 8, 15), "Independence Day");
        holidays.put(LocalDate.of(2026, 10, 2), "Gandhi Jayanti");
        holidays.put(LocalDate.of(2026, 10, 20), "Dussehra");
        holidays.put(LocalDate.of(2026, 11, 8), "Diwali");
        holidays.put(LocalDate.of(2026, 12, 25), "Christmas Day");
        return Collections.unmodifiableMap(holidays);
    }

    // Checks whether a given date falls on Saturday or Sunday
    private static boolean isWeekend(LocalDate date) {
        DayOfWeek dow = date.getDayOfWeek();
        return dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY;
    }

    // Checks whether a given date is present in the company holiday set
    private static boolean isPublicHoliday(LocalDate date, Set<LocalDate> holidayDates) {
        return holidayDates.contains(date);
    }

    // Validates that the requested leave range is chronologically valid
    private static boolean isValidDateRange(LocalDate startDate, LocalDate endDate) {
        return !endDate.isBefore(startDate);
    }

    // Collects all chargeable working dates inside the inclusive start-to-end window
    private static List<LocalDate> findChargeableLeaveDates(
            LocalDate startDate, LocalDate endDate, Set<LocalDate> holidayDates) {
        List<LocalDate> chargeableDates = new ArrayList<>();
        LocalDate cursor = startDate;
        while (!cursor.isAfter(endDate)) {
            if (!isWeekend(cursor) && !isPublicHoliday(cursor, holidayDates)) {
                chargeableDates.add(cursor);
            }
            cursor = cursor.plusDays(1);
        }
        return chargeableDates;
    }

    // Collects all weekend dates falling inside the inclusive leave request window
    private static List<LocalDate> findWeekendDatesInRange(LocalDate startDate, LocalDate endDate) {
        List<LocalDate> weekends = new ArrayList<>();
        LocalDate cursor = startDate;
        while (!cursor.isAfter(endDate)) {
            if (isWeekend(cursor)) {
                weekends.add(cursor);
            }
            cursor = cursor.plusDays(1);
        }
        return weekends;
    }

    // Collects all weekday public holidays excluded from leave deductions
    private static List<LocalDate> findWeekdayHolidaysInRange(
            LocalDate startDate, LocalDate endDate, Set<LocalDate> holidayDates) {
        List<LocalDate> weekdayHolidays = new ArrayList<>();
        LocalDate cursor = startDate;
        while (!cursor.isAfter(endDate)) {
            if (!isWeekend(cursor) && isPublicHoliday(cursor, holidayDates)) {
                weekdayHolidays.add(cursor);
            }
            cursor = cursor.plusDays(1);
        }
        return weekdayHolidays;
    }

    // Computes the next working date on which the employee returns to office
    private static LocalDate calculateReturnToWorkDate(LocalDate endDate, Set<LocalDate> holidayDates) {
        LocalDate returnDate = endDate.plusDays(1);
        while (isWeekend(returnDate) || isPublicHoliday(returnDate, holidayDates)) {
            returnDate = returnDate.plusDays(1);
        }
        return returnDate;
    }

    // Prints a complete breakdown of the leave application and updated leave balance
    private static void displayLeaveReport(
            String employeeName,
            LocalDate startDate,
            LocalDate endDate,
            int availableBalance,
            Map<LocalDate, String> holidayMap) {

        Set<LocalDate> holidayDates = new HashSet<>(holidayMap.keySet());
        long totalCalendarDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        List<LocalDate> chargeableDays = findChargeableLeaveDates(startDate, endDate, holidayDates);
        List<LocalDate> weekendDays = findWeekendDatesInRange(startDate, endDate);
        List<LocalDate> excludedHolidays = findWeekdayHolidaysInRange(startDate, endDate, holidayDates);
        LocalDate returnDate = calculateReturnToWorkDate(endDate, holidayDates);

        int requiredLeaves = chargeableDays.size();
        boolean approved = requiredLeaves <= availableBalance;

        System.out.println("\n================ LEAVE CALCULATION REPORT ================");
        System.out.println("Employee Name         : " + employeeName);
        System.out.println("Leave Period          : " + startDate.format(DISPLAY_FORMAT)
                + "  to  " + endDate.format(DISPLAY_FORMAT));
        System.out.println("Total Calendar Days   : " + totalCalendarDays);
        System.out.println("Weekend Days Excluded : " + weekendDays.size());
        System.out.println("Public Holidays Excl. : " + excludedHolidays.size());

        // Print excluded public holiday names for clarity
        for (LocalDate holiday : excludedHolidays) {
            System.out.println("   - " + holiday.format(DISPLAY_FORMAT) + " : " + holidayMap.get(holiday));
        }

        System.out.println("Chargeable Leave Days : " + requiredLeaves);
        System.out.println("Available Balance     : " + availableBalance);
        System.out.println("Approval Status       : "
                + (approved ? "APPROVED (Remaining balance: " + (availableBalance - requiredLeaves) + ")"
                : "INSUFFICIENT BALANCE (Short by " + (requiredLeaves - availableBalance) + " day(s))"));
        System.out.println("Return-to-Office Date : " + returnDate.format(DISPLAY_FORMAT));

        System.out.println("Chargeable Dates List :");
        if (chargeableDays.isEmpty()) {
            System.out.println("   (None — entire span falls on weekends/holidays)");
        } else {
            for (LocalDate date : chargeableDays) {
                System.out.println("   * " + date.format(DISPLAY_FORMAT));
            }
        }
        System.out.println("==========================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<LocalDate, String> companyHolidays = buildHolidayCalendar();

        System.out.println("=== Employee Leave Management & Holiday Calculator ===");
        System.out.print("Enter Employee Name: ");
        String employeeName = scanner.nextLine().trim();

        System.out.print("Enter Leave Start Date (yyyy-MM-dd): ");
        String startText = scanner.nextLine().trim();

        System.out.print("Enter Leave End Date (yyyy-MM-dd): ");
        String endText = scanner.nextLine().trim();

        System.out.print("Enter Current Leave Balance (press Enter for default " + DEFAULT_LEAVE_BALANCE + "): ");
        String balanceText = scanner.nextLine().trim();
        int balance = balanceText.isEmpty() ? DEFAULT_LEAVE_BALANCE : Integer.parseInt(balanceText);

        try {
            LocalDate startDate = LocalDate.parse(startText, INPUT_FORMAT);
            LocalDate endDate = LocalDate.parse(endText, INPUT_FORMAT);

            if (!isValidDateRange(startDate, endDate)) {
                System.out.println("Error: Leave end date cannot be earlier than start date.");
            } else {
                displayLeaveReport(employeeName, startDate, endDate, balance, companyHolidays);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date format. Please enter dates as yyyy-MM-dd.");
        }

        scanner.close();
    }
}
