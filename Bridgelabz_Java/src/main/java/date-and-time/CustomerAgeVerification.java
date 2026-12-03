/*
 * Program     : Customer Age & Eligibility Verification System
 * Description : Evaluates banking customer eligibility (adult 18+ and senior 60+ tiers)
 *               from date of birth using LocalDate, Period, and ChronoUnit, while reporting
 *               exact age breakdowns and upcoming milestone dates.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class CustomerAgeVerification {

    // Minimum legal age for standard adult banking accounts
    private static final int ADULT_AGE_LIMIT = 18;

    // Threshold age for senior citizen interest benefits
    private static final int SENIOR_AGE_LIMIT = 60;

    // Formatter for reading and presenting dates consistently
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Parses a dd-MM-yyyy date string into a LocalDate instance
    private static LocalDate parseBirthDate(String rawInput) {
        return LocalDate.parse(rawInput.trim(), DATE_FORMAT);
    }

    // Validates that the date of birth is not in the future relative to the reference date
    private static boolean isValidBirthDate(LocalDate birthDate, LocalDate referenceDate) {
        return !birthDate.isAfter(referenceDate);
    }

    // Computes exact age breakdown (years, months, days) using Period
    private static Period computeExactAge(LocalDate birthDate, LocalDate referenceDate) {
        return Period.between(birthDate, referenceDate);
    }

    // Checks whether the customer satisfies the adult account requirement (18+)
    private static boolean isAdultEligible(LocalDate birthDate, LocalDate referenceDate) {
        return computeExactAge(birthDate, referenceDate).getYears() >= ADULT_AGE_LIMIT;
    }

    // Checks whether the customer qualifies for senior citizen account perks (60+)
    private static boolean isSeniorCitizen(LocalDate birthDate, LocalDate referenceDate) {
        return computeExactAge(birthDate, referenceDate).getYears() >= SENIOR_AGE_LIMIT;
    }

    // Determines the account category string based on age rules
    private static String classifyAccountTier(LocalDate birthDate, LocalDate referenceDate) {
        int years = computeExactAge(birthDate, referenceDate).getYears();
        if (years >= SENIOR_AGE_LIMIT) {
            return "Senior Citizen Savings Account (Eligible for 0.50% bonus interest)";
        } else if (years >= ADULT_AGE_LIMIT) {
            return "Standard Adult Savings Account";
        }
        return "Minor Guardian Account (Not yet eligible for independent adult account)";
    }

    // Computes total calendar days lived from date of birth to reference date
    private static long computeDaysLived(LocalDate birthDate, LocalDate referenceDate) {
        return ChronoUnit.DAYS.between(birthDate, referenceDate);
    }

    // Finds the next birthday on or after the reference date and handles Feb 29 safely
    private static LocalDate findNextBirthday(LocalDate birthDate, LocalDate referenceDate) {
        LocalDate upcoming = birthDate.withYear(referenceDate.getYear());
        if (upcoming.isBefore(referenceDate)) {
            upcoming = birthDate.withYear(referenceDate.getYear() + 1);
        }
        return upcoming;
    }

    // Computes how many days remain until the customer's next birthday
    private static long daysUntilNextBirthday(LocalDate birthDate, LocalDate referenceDate) {
        LocalDate nextBirthday = findNextBirthday(birthDate, referenceDate);
        return ChronoUnit.DAYS.between(referenceDate, nextBirthday);
    }

    // Computes the exact date on which a minor customer reaches adult eligibility
    private static LocalDate adultEligibilityDate(LocalDate birthDate) {
        return birthDate.plusYears(ADULT_AGE_LIMIT);
    }

    // Prints a complete verification summary for one customer
    private static void displayVerificationReport(String customerName, LocalDate birthDate, LocalDate today) {
        Period age = computeExactAge(birthDate, today);
        long totalDays = computeDaysLived(birthDate, today);
        long daysToBirthday = daysUntilNextBirthday(birthDate, today);

        System.out.println("\n========== CUSTOMER ELIGIBILITY REPORT ==========");
        System.out.println("Customer Name     : " + customerName);
        System.out.println("Date of Birth     : " + birthDate.format(DATE_FORMAT));
        System.out.println("Verification Date : " + today.format(DATE_FORMAT));
        System.out.printf("Exact Age         : %d years, %d months, %d days%n",
                age.getYears(), age.getMonths(), age.getDays());
        System.out.println("Total Days Lived  : " + totalDays);
        System.out.println("Adult Eligible    : " + (isAdultEligible(birthDate, today) ? "YES" : "NO"));
        System.out.println("Senior Citizen    : " + (isSeniorCitizen(birthDate, today) ? "YES" : "NO"));
        System.out.println("Recommended Tier  : " + classifyAccountTier(birthDate, today));

        // Inform minor applicants of the exact date they turn 18
        if (!isAdultEligible(birthDate, today)) {
            LocalDate turnsAdultOn = adultEligibilityDate(birthDate);
            long daysRemaining = ChronoUnit.DAYS.between(today, turnsAdultOn);
            System.out.println("Turns 18 On       : " + turnsAdultOn.format(DATE_FORMAT)
                    + " (" + daysRemaining + " days remaining)");
        }

        if (daysToBirthday == 0) {
            System.out.println("Birthday Note     : Today is the customer's birthday!");
        } else {
            System.out.println("Next Birthday     : " + findNextBirthday(birthDate, today).format(DATE_FORMAT)
                    + " (in " + daysToBirthday + " days)");
        }
        System.out.println("=================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDate verificationDate = LocalDate.now();

        System.out.println("=== Bank Customer Age & Eligibility Verification ===");
        System.out.print("Enter customer full name: ");
        String customerName = scanner.nextLine().trim();

        System.out.print("Enter date of birth (dd-MM-yyyy): ");
        String dobText = scanner.nextLine().trim();

        try {
            LocalDate birthDate = parseBirthDate(dobText);

            // Reject future dates before running age calculations
            if (!isValidBirthDate(birthDate, verificationDate)) {
                System.out.println("Error: Date of birth cannot be later than today ("
                        + verificationDate.format(DATE_FORMAT) + ").");
            } else {
                displayVerificationReport(customerName, birthDate, verificationDate);
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date format. Please enter the birth date as dd-MM-yyyy.");
        }

        scanner.close();
    }
}
