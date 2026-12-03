/*
 * Program     : Subscription Expiry, Renewal & Billing System
 * Description : Manages streaming platform subscription lifecycles using calendar-based
 *               Period additions, month-end date clamping, grace-period tracking, and
 *               renewal countdown calculations via LocalDate, Period, and ChronoUnit.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class SubscriptionBilling {

    // Grace period after expiry during which content access remains temporarily open
    private static final int GRACE_PERIOD_DAYS = 7;

    // Renewal reminder notification window prior to expiry
    private static final int REMINDER_LEAD_DAYS = 5;

    // Date formatters for user input and invoice output
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    // Maps plan choice to a calendar-based Period (avoids fixed 30-day drift)
    private static Period resolvePlanPeriod(String planCode) {
        switch (planCode.toUpperCase()) {
            case "MONTHLY":
                return Period.ofMonths(1);
            case "QUARTERLY":
                return Period.ofMonths(3);
            case "HALF_YEARLY":
                return Period.ofMonths(6);
            case "ANNUAL":
                return Period.ofYears(1);
            default:
                return Period.ofMonths(1);
        }
    }

    // Returns the subscription price in INR for the selected billing tier
    private static double resolvePlanPriceInr(String planCode) {
        switch (planCode.toUpperCase()) {
            case "MONTHLY":
                return 299.00;
            case "QUARTERLY":
                return 799.00;
            case "HALF_YEARLY":
                return 1499.00;
            case "ANNUAL":
                return 2699.00;
            default:
                return 299.00;
        }
    }

    // Computes expiry date using calendar-aware Period addition (e.g., Jan 31 + 1 month = Feb 28/29)
    private static LocalDate calculateExpiryDate(LocalDate startDate, Period planPeriod, int cycles) {
        LocalDate expiry = startDate;
        for (int i = 0; i < cycles; i++) {
            expiry = expiry.plus(planPeriod);
        }
        return expiry;
    }

    // Computes the final grace-period cutoff date after expiration
    private static LocalDate calculateGraceDeadline(LocalDate expiryDate) {
        return expiryDate.plusDays(GRACE_PERIOD_DAYS);
    }

    // Computes when the automated billing reminder email should be dispatched
    private static LocalDate calculateReminderDate(LocalDate expiryDate) {
        return expiryDate.minusDays(REMINDER_LEAD_DAYS);
    }

    // Calculates total active calendar days granted across the subscription window
    private static long computeTotalSubscriptionDays(LocalDate startDate, LocalDate expiryDate) {
        return ChronoUnit.DAYS.between(startDate, expiryDate);
    }

    // Determines live subscription status relative to a reference billing date
    private static String evaluateSubscriptionStatus(LocalDate expiryDate, LocalDate referenceDate) {
        if (referenceDate.isBefore(expiryDate)) {
            long remaining = ChronoUnit.DAYS.between(referenceDate, expiryDate);
            if (remaining <= REMINDER_LEAD_DAYS) {
                return "ACTIVE — Renewal Due Soon (" + remaining + " day(s) left)";
            }
            return "ACTIVE (" + remaining + " day(s) remaining)";
        } else if (referenceDate.isEqual(expiryDate)) {
            return "EXPIRES TODAY — Immediate renewal recommended";
        } else if (!referenceDate.isAfter(calculateGraceDeadline(expiryDate))) {
            long graceLeft = ChronoUnit.DAYS.between(referenceDate, calculateGraceDeadline(expiryDate));
            return "IN GRACE PERIOD (" + graceLeft + " day(s) before suspension)";
        }
        long overdue = ChronoUnit.DAYS.between(expiryDate, referenceDate);
        return "EXPIRED (" + overdue + " day(s) overdue)";
    }

    // Computes the next renewal expiry date if the subscriber renews on the current expiry date
    private static LocalDate previewNextRenewalDate(LocalDate currentExpiry, Period planPeriod) {
        return currentExpiry.plus(planPeriod);
    }

    // Prints a detailed billing statement and lifecycle timeline
    private static void printBillingSummary(
            String subscriberName,
            String planCode,
            LocalDate startDate,
            int cycles,
            LocalDate checkDate) {

        Period planPeriod = resolvePlanPeriod(planCode);
        double unitPrice = resolvePlanPriceInr(planCode);
        double totalBilled = unitPrice * cycles;

        LocalDate expiryDate = calculateExpiryDate(startDate, planPeriod, cycles);
        LocalDate reminderDate = calculateReminderDate(expiryDate);
        LocalDate graceDeadline = calculateGraceDeadline(expiryDate);
        LocalDate nextRenewalExpiry = previewNextRenewalDate(expiryDate, planPeriod);
        long totalDays = computeTotalSubscriptionDays(startDate, expiryDate);
        double effectiveDailyCost = totalBilled / Math.max(1, totalDays);

        System.out.println("\n=============== SUBSCRIPTION BILLING STATEMENT ===============");
        System.out.println("Subscriber Name      : " + subscriberName);
        System.out.println("Selected Plan        : " + planCode.toUpperCase() + " x " + cycles + " cycle(s)");
        System.out.println("Activation Date      : " + startDate.format(DISPLAY_FORMAT));
        System.out.println("Expiry Date          : " + expiryDate.format(DISPLAY_FORMAT));
        System.out.println("Total Active Days    : " + totalDays + " days");
        System.out.printf("Total Amount Billed  : INR %.2f (INR %.2f / day)%n", totalBilled, effectiveDailyCost);
        System.out.println("Reminder Trigger On  : " + reminderDate.format(DISPLAY_FORMAT));
        System.out.println("Grace Period Ends    : " + graceDeadline.format(DISPLAY_FORMAT));
        System.out.println("Status As Of " + checkDate.format(DISPLAY_FORMAT) + " : "
                + evaluateSubscriptionStatus(expiryDate, checkDate));
        System.out.println("Next Renewal End     : " + nextRenewalExpiry.format(DISPLAY_FORMAT));
        System.out.println("==============================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Streaming Subscription Expiry & Billing System ===");
        System.out.print("Enter Subscriber Name: ");
        String subscriberName = scanner.nextLine().trim();

        System.out.print("Choose Plan (MONTHLY / QUARTERLY / HALF_YEARLY / ANNUAL): ");
        String planCode = scanner.nextLine().trim();

        System.out.print("Enter Subscription Start Date (yyyy-MM-dd): ");
        String startText = scanner.nextLine().trim();

        System.out.print("Enter Number of Billing Cycles Paid (e.g., 1): ");
        int cycles = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter Reference Check Date (yyyy-MM-dd, or press Enter for today): ");
        String refText = scanner.nextLine().trim();

        try {
            LocalDate startDate = LocalDate.parse(startText, INPUT_FORMAT);
            LocalDate checkDate = refText.isEmpty() ? LocalDate.now() : LocalDate.parse(refText, INPUT_FORMAT);

            if (cycles <= 0) {
                System.out.println("Error: Billing cycles must be at least 1.");
            } else {
                printBillingSummary(subscriberName, planCode, startDate, cycles, checkDate);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }

        scanner.close();
    }
}
