/*
 * Program     : International Flight Schedule & Time Zone Converter
 * Description : Calculates international flight arrival times across destination time zones,
 *               actual flight durations via UTC Instants, date-line crossings, and connecting
 *               layover windows using ZonedDateTime, ZoneId, Instant, and Duration.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class FlightSchedule {

    // Formatters for input parsing and boarding-pass style output
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter BOARDING_FORMAT =
            DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm z (XXX)");

    // Minimum safe international connection layover in minutes
    private static final long MIN_CONNECTION_MINUTES = 90L;

    // Builds a ZonedDateTime from local date-time and an IANA zone ID
    private static ZonedDateTime createDepartureTimestamp(LocalDateTime localDeparture, ZoneId originZone) {
        return ZonedDateTime.of(localDeparture, originZone);
    }

    // Computes arrival timestamp in the destination time zone by adding duration to the UTC Instant
    private static ZonedDateTime calculateArrivalInDestination(
            ZonedDateTime departure, Duration flightDuration, ZoneId destinationZone) {
        Instant arrivalInstant = departure.toInstant().plus(flightDuration);
        return arrivalInstant.atZone(destinationZone);
    }

    // Computes true elapsed flight duration between two ZonedDateTimes across different zones
    private static Duration calculateElapsedDuration(ZonedDateTime departure, ZonedDateTime arrival) {
        return Duration.between(departure.toInstant(), arrival.toInstant());
    }

    // Determines calendar day difference between origin departure date and destination arrival date
    private static long computeCalendarDayShift(ZonedDateTime departure, ZonedDateTime arrival) {
        return ChronoUnit.DAYS.between(departure.toLocalDate(), arrival.toLocalDate());
    }

    // Calculates time zone offset difference in hours between origin and destination at flight time
    private static double computeOffsetDifferenceHours(ZonedDateTime departure, ZonedDateTime arrival) {
        int originSeconds = departure.getOffset().getTotalSeconds();
        int destSeconds = arrival.getOffset().getTotalSeconds();
        return (destSeconds - originSeconds) / 3600.0;
    }

    // Computes boarding gate opening time (45 minutes before departure in origin local time)
    private static ZonedDateTime computeBoardingTime(ZonedDateTime departure) {
        return departure.minusMinutes(45);
    }

    // Checks whether a connecting flight has sufficient layover buffer
    private static boolean isValidConnection(ZonedDateTime firstArrival, ZonedDateTime nextDeparture) {
        Duration layover = Duration.between(firstArrival.toInstant(), nextDeparture.toInstant());
        return layover.toMinutes() >= MIN_CONNECTION_MINUTES;
    }

    // Formats a Duration into "Xh Ym" text
    private static String formatDuration(Duration duration) {
        long minutes = Math.max(0, duration.toMinutes());
        return String.format("%dh %02dm", minutes / 60, minutes % 60);
    }

    // Formats the day-change badge shown on airline itineraries (+1 day, -1 day, or Same day)
    private static String formatDayShiftLabel(long dayShift) {
        if (dayShift > 0) {
            return "+" + dayShift + " day(s) in destination local calendar";
        } else if (dayShift < 0) {
            return dayShift + " day(s) (International Date Line crossing)";
        }
        return "Same calendar day";
    }

    // Prints full flight itinerary details including UTC reference and timezone offset delta
    private static void displayFlightItinerary(
            String flightCode, ZonedDateTime departure, ZonedDateTime arrival) {
        Duration elapsed = calculateElapsedDuration(departure, arrival);
        long dayShift = computeCalendarDayShift(departure, arrival);
        double offsetDelta = computeOffsetDifferenceHours(departure, arrival);
        ZonedDateTime boarding = computeBoardingTime(departure);

        System.out.println("\n================ INTERNATIONAL FLIGHT ITINERARY ================");
        System.out.println("Flight Number       : " + flightCode);
        System.out.println("Boarding Opens      : " + boarding.format(BOARDING_FORMAT));
        System.out.println("Departure (Local)   : " + departure.format(BOARDING_FORMAT));
        System.out.println("Departure (UTC)     : " + departure.toInstant());
        System.out.println("Arrival (Local)     : " + arrival.format(BOARDING_FORMAT));
        System.out.println("Arrival (UTC)       : " + arrival.toInstant());
        System.out.println("Flight Duration     : " + formatDuration(elapsed));
        System.out.printf("Time Zone Shift     : %+.1f hours%n", offsetDelta);
        System.out.println("Calendar Day Change : " + formatDayShiftLabel(dayShift));
        System.out.println("================================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== International Flight Schedule & Time Zone Converter ===");
        System.out.print("Enter Flight Number (e.g., AI-101): ");
        String flightCode = scanner.nextLine().trim();

        System.out.print("Enter Origin Time Zone (e.g., Asia/Kolkata): ");
        String originZoneText = scanner.nextLine().trim();

        System.out.print("Enter Destination Time Zone (e.g., America/New_York): ");
        String destZoneText = scanner.nextLine().trim();

        System.out.print("Enter Departure Date & Time in Origin Zone (yyyy-MM-dd HH:mm): ");
        String depText = scanner.nextLine().trim();

        System.out.print("Enter Flight Duration Hours: ");
        long hours = Long.parseLong(scanner.nextLine().trim());

        System.out.print("Enter Flight Duration Minutes: ");
        long minutes = Long.parseLong(scanner.nextLine().trim());

        try {
            ZoneId originZone = ZoneId.of(originZoneText);
            ZoneId destZone = ZoneId.of(destZoneText);
            LocalDateTime localDep = LocalDateTime.parse(depText, INPUT_FORMAT);
            Duration flightDuration = Duration.ofHours(hours).plusMinutes(minutes);

            ZonedDateTime departure = createDepartureTimestamp(localDep, originZone);
            ZonedDateTime arrival = calculateArrivalInDestination(departure, flightDuration, destZone);
            displayFlightItinerary(flightCode, departure, arrival);

            // Optional connecting flight layover validation
            System.out.print("\nCheck connecting flight layover? (yes/no): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                System.out.print("Enter Connecting Departure Time in Destination Zone (yyyy-MM-dd HH:mm): ");
                LocalDateTime nextLocalDep = LocalDateTime.parse(scanner.nextLine().trim(), INPUT_FORMAT);
                ZonedDateTime nextDeparture = ZonedDateTime.of(nextLocalDep, destZone);
                Duration layover = Duration.between(arrival.toInstant(), nextDeparture.toInstant());

                System.out.println("Layover Duration    : " + formatDuration(layover));
                System.out.println("Connection Status   : "
                        + (isValidConnection(arrival, nextDeparture)
                        ? "FEASIBLE (Meets 90-minute minimum buffer)"
                        : "RISKY / INVALID (Less than 90 minutes available)"));
            }
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date-time format. Use yyyy-MM-dd HH:mm.");
        } catch (Exception ex) {
            System.out.println("Invalid time zone ID provided: " + ex.getMessage());
        }

        scanner.close();
    }
}
