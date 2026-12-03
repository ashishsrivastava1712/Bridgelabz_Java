/*
 * Program     : Real-Time Suspicious Login Detection
 * Description : Monitors authentication events to flag brute-force attempts, impossible
 *               geo-hops, untrusted devices, and odd-hour logins using a custom
 *               LoginAnalyzer functional interface, Predicate, BiPredicate, Function, and Streams.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class SuspiciousLoginDetector {

    // Static nested model capturing telemetry for a single authentication attempt
    static class LoginRecord {
        private final String eventId;
        private final String username;
        private final String sourceCountry;
        private final String homeCountry;
        private final int loginHour24;
        private final int failedAttemptsBeforeSuccess;
        private final boolean knownDevice;
        private final boolean vpnOrTorDetected;

        LoginRecord(
                String eventId,
                String username,
                String sourceCountry,
                String homeCountry,
                int loginHour24,
                int failedAttemptsBeforeSuccess,
                boolean knownDevice,
                boolean vpnOrTorDetected) {
            this.eventId = eventId;
            this.username = username;
            this.sourceCountry = sourceCountry;
            this.homeCountry = homeCountry;
            this.loginHour24 = loginHour24;
            this.failedAttemptsBeforeSuccess = failedAttemptsBeforeSuccess;
            this.knownDevice = knownDevice;
            this.vpnOrTorDetected = vpnOrTorDetected;
        }

        String getEventId() {
            return eventId;
        }

        String getUsername() {
            return username;
        }

        String getSourceCountry() {
            return sourceCountry;
        }

        String getHomeCountry() {
            return homeCountry;
        }

        int getLoginHour24() {
            return loginHour24;
        }

        int getFailedAttemptsBeforeSuccess() {
            return failedAttemptsBeforeSuccess;
        }

        boolean isKnownDevice() {
            return knownDevice;
        }

        boolean isVpnOrTorDetected() {
            return vpnOrTorDetected;
        }
    }

    // Custom functional interface producing a numeric threat score (0-100) for a login event
    @FunctionalInterface
    interface LoginAnalyzer {
        int assessThreatScore(LoginRecord record);
    }

    // Reads one login record interactively from the console
    private static LoginRecord readLoginRecord(Scanner scanner, int index) {
        System.out.println("\n--- Login Telemetry Event #" + index + " ---");
        System.out.print("Event ID (e.g., AUTH-901): ");
        String id = scanner.nextLine().trim();

        System.out.print("Username (e.g., priya.nair): ");
        String user = scanner.nextLine().trim();

        System.out.print("Login Source Country (e.g., India, Germany, Russia): ");
        String source = scanner.nextLine().trim();

        System.out.print("Registered Home Country (e.g., India): ");
        String home = scanner.nextLine().trim();

        System.out.print("Login Hour (0-23): ");
        int hour = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Consecutive Failed Attempts Prior to Login: ");
        int failed = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Is Device Recognized/Trusted? (true/false): ");
        boolean knownDevice = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("VPN / Tor Exit Node Detected? (true/false): ");
        boolean vpn = Boolean.parseBoolean(scanner.nextLine().trim());

        return new LoginRecord(id, user, source, home, hour, failed, knownDevice, vpn);
    }

    // Builds human-readable reasons explaining why a login event raised threat points
    private static String collectAlertIndicators(
            LoginRecord record,
            Predicate<LoginRecord> bruteForceCheck,
            Predicate<LoginRecord> oddHourCheck,
            BiPredicate<LoginRecord, Set<String>> highRiskGeoCheck,
            Set<String> highRiskRegions) {

        List<String> flags = new ArrayList<>();
        if (bruteForceCheck.test(record)) {
            flags.add("BruteForce(" + record.getFailedAttemptsBeforeSuccess() + " fails)");
        }
        if (!record.getSourceCountry().equalsIgnoreCase(record.getHomeCountry())) {
            flags.add("ForeignCountry(" + record.getSourceCountry() + ")");
        }
        if (highRiskGeoCheck.test(record, highRiskRegions)) {
            flags.add("WatchlistGeo");
        }
        if (oddHourCheck.test(record)) {
            flags.add("OddHour(" + record.getLoginHour24() + ":00)");
        }
        if (!record.isKnownDevice()) {
            flags.add("UnrecognizedDevice");
        }
        if (record.isVpnOrTorDetected()) {
            flags.add("VPN/Tor");
        }
        return flags.isEmpty() ? "None" : String.join(", ", flags);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // High-risk threat intelligence watchlist countries for demo rules
        Set<String> watchlistCountries = new HashSet<>(
                Arrays.asList("NORTH KOREA", "UNKNOWN", "TOR-EXIT", "SANCTIONED"));

        System.out.println("=== Real-Time Suspicious Login Detection System ===");
        System.out.print("Enter number of authentication events to analyze: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<LoginRecord> events = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            events.add(readLoginRecord(scanner, i));
        }

        // Predicates checking individual anomaly indicators
        Predicate<LoginRecord> bruteForceIndicator = r -> r.getFailedAttemptsBeforeSuccess() >= 4;
        Predicate<LoginRecord> oddHourIndicator = r -> r.getLoginHour24() >= 1 && r.getLoginHour24() <= 4;
        Predicate<LoginRecord> untrustedDeviceIndicator = r -> !r.isKnownDevice();
        Predicate<LoginRecord> anonymizerIndicator = LoginRecord::isVpnOrTorDetected;

        // BiPredicate testing login origin against the threat-intelligence watchlist
        BiPredicate<LoginRecord, Set<String>> watchlistGeoIndicator =
                (record, watchlist) -> watchlist.contains(record.getSourceCountry().toUpperCase());

        // Custom LoginAnalyzer functional interface calculating composite threat score
        LoginAnalyzer threatScorer = record -> {
            int score = 0;
            if (bruteForceIndicator.test(record)) {
                score += 30;
            }
            if (!record.getSourceCountry().equalsIgnoreCase(record.getHomeCountry())) {
                score += 20;
            }
            if (watchlistGeoIndicator.test(record, watchlistCountries)) {
                score += 25;
            }
            if (oddHourIndicator.test(record)) {
                score += 10;
            }
            if (untrustedDeviceIndicator.test(record)) {
                score += 15;
            }
            if (anonymizerIndicator.test(record)) {
                score += 20;
            }
            return Math.min(100, score);
        };

        // Function converting numeric threat score into SOC enforcement response
        Function<Integer, String> responseActionResolver = score -> {
            if (score >= 65) {
                return "BLOCK & LOCK ACCOUNT";
            } else if (score >= 35) {
                return "TRIGGER MFA CHALLENGE";
            }
            return "ALLOW LOGIN";
        };

        // Stream API filtering suspicious events (score >= 35)
        List<LoginRecord> flaggedEvents = events.stream()
                .filter(e -> threatScorer.assessThreatScore(e) >= 35)
                .collect(Collectors.toList());

        System.out.println("\n================ AUTHENTICATION SECURITY MONITOR ================");
        for (LoginRecord record : events) {
            int threatScore = threatScorer.assessThreatScore(record);
            String enforcement = responseActionResolver.apply(threatScore);
            String indicators = collectAlertIndicators(
                    record, bruteForceIndicator, oddHourIndicator, watchlistGeoIndicator, watchlistCountries);

            System.out.printf("[%s] User: %-14s | Threat: %3d/100 | Action: %-22s%n",
                    record.getEventId(), record.getUsername(), threatScore, enforcement);
            System.out.println("   Signals: " + indicators);
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.println("Total Events Analyzed: " + events.size()
                + " | Suspicious Alerts Triggered: " + flaggedEvents.size());
        System.out.println("=================================================================");

        scanner.close();
    }
}
