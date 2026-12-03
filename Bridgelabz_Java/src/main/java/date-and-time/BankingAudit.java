/*
 * Program     : Global Banking Transaction Audit & Time Zone Management
 * Description : Normalizes multinational bank transactions recorded in different local
 *               time zones into UTC Instants for strict chronological auditing, gap
 *               analysis, and headquarters-local reporting.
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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class BankingAudit {

    // Formatter used for displaying timestamps cleanly across reports
    private static final DateTimeFormatter DISPLAY_FORMAT =
            DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss z");

    // Formatter for parsing user-entered local date and time
    private static final DateTimeFormatter INPUT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Threshold in seconds below which consecutive account transactions raise an alert
    private static final long RAPID_TXN_THRESHOLD_SECONDS = 120L;

    // Static nested model representing a single cross-border banking transaction
    static class BankTransaction {
        private final String txnId;
        private final String accountHolder;
        private final double amountUsd;
        private final ZonedDateTime localTimestamp;
        private final Instant utcInstant;

        // Constructs a transaction and immediately normalizes its timestamp to a UTC Instant
        BankTransaction(String txnId, String accountHolder, double amountUsd, ZonedDateTime localTimestamp) {
            this.txnId = txnId;
            this.accountHolder = accountHolder;
            this.amountUsd = amountUsd;
            this.localTimestamp = localTimestamp;
            this.utcInstant = localTimestamp.toInstant();
        }

        String getTxnId() {
            return txnId;
        }

        String getAccountHolder() {
            return accountHolder;
        }

        double getAmountUsd() {
            return amountUsd;
        }

        ZonedDateTime getLocalTimestamp() {
            return localTimestamp;
        }

        Instant getUtcInstant() {
            return utcInstant;
        }

        // Converts this transaction's instant into any requested reporting time zone
        ZonedDateTime inTimeZone(ZoneId targetZone) {
            return utcInstant.atZone(targetZone);
        }
    }

    // Sorts a copy of the transaction list in strict chronological order using UTC Instants
    private static List<BankTransaction> sortChronologically(List<BankTransaction> transactions) {
        List<BankTransaction> ordered = new ArrayList<>(transactions);
        ordered.sort(Comparator.comparing(BankTransaction::getUtcInstant));
        return ordered;
    }

    // Computes elapsed duration between two transactions using their normalized Instants
    private static Duration measureGap(BankTransaction earlier, BankTransaction later) {
        return Duration.between(earlier.getUtcInstant(), later.getUtcInstant());
    }

    // Formats a Duration cleanly into hours, minutes, and seconds
    private static String formatDuration(Duration duration) {
        long totalSeconds = Math.abs(duration.getSeconds());
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02dh %02dm %02ds", hours, minutes, seconds);
    }

    // Builds sample global transactions spanning Mumbai, London, New York, Tokyo, and Singapore
    private static List<BankTransaction> loadSampleTransactions() {
        List<BankTransaction> ledger = new ArrayList<>();
        ledger.add(new BankTransaction(
                "TXN-901", "Rohan Mehta", 4250.00,
                ZonedDateTime.of(2026, 10, 22, 14, 10, 15, 0, ZoneId.of("Asia/Kolkata"))));
        ledger.add(new BankTransaction(
                "TXN-902", "Priya Nair", 12800.50,
                ZonedDateTime.of(2026, 10, 22, 9, 41, 10, 0, ZoneId.of("Europe/London"))));
        ledger.add(new BankTransaction(
                "TXN-903", "Vikram Kapoor", 890.75,
                ZonedDateTime.of(2026, 10, 22, 4, 38, 40, 0, ZoneId.of("America/New_York"))));
        ledger.add(new BankTransaction(
                "TXN-904", "Ananya Sharma", 6400.00,
                ZonedDateTime.of(2026, 10, 22, 17, 42, 0, 0, ZoneId.of("Asia/Tokyo"))));
        ledger.add(new BankTransaction(
                "TXN-905", "Kabir Verma", 3120.25,
                ZonedDateTime.of(2026, 10, 22, 16, 40, 50, 0, ZoneId.of("Asia/Singapore"))));
        return ledger;
    }

    // Reads additional transactions interactively from the user
    private static void collectUserTransactions(Scanner scanner, List<BankTransaction> ledger) {
        System.out.print("Enter number of additional transactions to record (0 for sample only): ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Transaction #" + i + " ---");
            System.out.print("Transaction ID (e.g., TXN-910): ");
            String id = scanner.nextLine().trim();

            System.out.print("Account Holder Name: ");
            String holder = scanner.nextLine().trim();

            System.out.print("Amount (USD): ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Local Date & Time (yyyy-MM-dd HH:mm:ss): ");
            String rawTime = scanner.nextLine().trim();

            System.out.print("IANA Time Zone (e.g., Asia/Kolkata, America/New_York, Europe/London): ");
            String zoneText = scanner.nextLine().trim();

            try {
                LocalDateTime localDateTime = LocalDateTime.parse(rawTime, INPUT_FORMAT);
                ZoneId zone = ZoneId.of(zoneText);
                ledger.add(new BankTransaction(id, holder, amount, ZonedDateTime.of(localDateTime, zone)));
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date-time format; skipping entry.");
            } catch (Exception ex) {
                System.out.println("Invalid time zone ID '" + zoneText + "'; skipping entry.");
            }
        }
    }

    // Displays the chronologically audited ledger converted to UTC and headquarters time zone
    private static void printAuditReport(List<BankTransaction> sortedLedger, ZoneId hqZone) {
        System.out.println("\n==================== GLOBAL TRANSACTION AUDIT REPORT ====================");
        System.out.println("Headquarters Reporting Zone: " + hqZone);
        System.out.println("-------------------------------------------------------------------------");

        double totalVolume = 0.0;
        int rapidAlerts = 0;

        for (int i = 0; i < sortedLedger.size(); i++) {
            BankTransaction current = sortedLedger.get(i);
            totalVolume += current.getAmountUsd();

            System.out.printf("%d. [%s] %-15s | USD %10.2f%n",
                    i + 1, current.getTxnId(), current.getAccountHolder(), current.getAmountUsd());
            System.out.println("   Origin Local : " + current.getLocalTimestamp().format(DISPLAY_FORMAT));
            System.out.println("   UTC Instant  : " + current.getUtcInstant());
            System.out.println("   HQ Local     : " + current.inTimeZone(hqZone).format(DISPLAY_FORMAT));

            // Compare with the previous transaction to compute elapsed gap and flag rapid activity
            if (i > 0) {
                Duration gap = measureGap(sortedLedger.get(i - 1), current);
                boolean isRapid = gap.getSeconds() <= RAPID_TXN_THRESHOLD_SECONDS;
                if (isRapid) {
                    rapidAlerts++;
                }
                System.out.println("   Gap Since Previous : " + formatDuration(gap)
                        + (isRapid ? "  [ALERT: Rapid Sequence]" : ""));
            }
        }

        // Compute total audit window spanning earliest to latest transaction
        if (sortedLedger.size() >= 2) {
            Duration window = measureGap(sortedLedger.get(0), sortedLedger.get(sortedLedger.size() - 1));
            System.out.println("-------------------------------------------------------------------------");
            System.out.println("Total Audited Transactions : " + sortedLedger.size());
            System.out.printf("Total Transaction Volume   : USD %.2f%n", totalVolume);
            System.out.println("Audit Time Window          : " + formatDuration(window));
            System.out.println("Rapid Sequence Alerts      : " + rapidAlerts);
        }
        System.out.println("=========================================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Start with predefined multi-region banking transactions
        List<BankTransaction> ledger = loadSampleTransactions();

        System.out.println("=== Global Banking Transaction Audit System ===");
        collectUserTransactions(scanner, ledger);

        // Ask user for the headquarters reporting time zone (defaults to Asia/Kolkata)
        System.out.print("\nEnter headquarters reporting time zone (press Enter for Asia/Kolkata): ");
        String hqInput = scanner.nextLine().trim();
        ZoneId hqZone = hqInput.isEmpty() ? ZoneId.of("Asia/Kolkata") : ZoneId.of(hqInput);

        // Normalize and sort all transactions strictly by UTC Instant
        List<BankTransaction> auditedOrder = sortChronologically(ledger);
        printAuditReport(auditedOrder, hqZone);

        scanner.close();
    }
}
