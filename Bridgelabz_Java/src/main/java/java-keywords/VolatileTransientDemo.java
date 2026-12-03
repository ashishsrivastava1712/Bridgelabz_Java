/*
 * Program     : Volatile and Transient Keywords Demonstration
 * Description : Demonstrates 'volatile' for cross-thread visibility in a live
 *               transaction monitor and 'transient' to exclude sensitive fields
 *               such as an account PIN during Java object serialization.
 * Author      : Ashish Srivastava
 * Date        : 07/10/2026
 */

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

public class VolatileTransientDemo {

    // Shared monitor using 'volatile' so updates are immediately visible across threads
    static class TransactionMonitor {
        private volatile boolean processingActive = true;
        private volatile int completedBatches = 0;

        // Increments completed batch counter from worker thread
        public void recordBatchCompletion() {
            completedBatches++;
        }

        // Signals worker thread to stop safely across CPU caches
        public void stopMonitoring() {
            processingActive = false;
        }

        public boolean isProcessingActive() {
            return processingActive;
        }

        public int getCompletedBatches() {
            return completedBatches;
        }
    }

    // Serializable banking session where security PIN is marked 'transient'
    static class SecureAccountSession implements Serializable {
        private static final long serialVersionUID = 1L;

        private String accountHolder;
        private double accountBalance;
        // Transient prevents the secret PIN from being written to serialized bytes
        private transient String securityPin;

        public SecureAccountSession(String accountHolder, double accountBalance, String securityPin) {
            this.accountHolder = accountHolder;
            this.accountBalance = accountBalance;
            this.securityPin = securityPin;
        }

        // Prints current session fields to compare pre- and post-serialization state
        public void displaySession(String stageLabel) {
            System.out.println("\n--- " + stageLabel + " ---");
            System.out.println("Account Holder : " + accountHolder);
            System.out.printf("Balance        : Rs. %.2f%n", accountBalance);
            System.out.println("Security PIN   : " + (securityPin == null ? "[NOT SERIALIZED / null]" : securityPin));
        }
    }

    // Demonstrates volatile visibility using a short background worker thread
    private static void runVolatileDemo(int targetBatches) throws InterruptedException {
        TransactionMonitor monitor = new TransactionMonitor();

        // Worker thread processes batches while volatile flag remains true
        Thread worker = new Thread(() -> {
            while (monitor.isProcessingActive() && monitor.getCompletedBatches() < targetBatches) {
                monitor.recordBatchCompletion();
                System.out.println("[Worker Thread] Processed batch #" + monitor.getCompletedBatches());
                try {
                    Thread.sleep(60);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            monitor.stopMonitoring();
        });

        System.out.println("\n=== 1. Volatile Visibility Demo ===");
        worker.start();
        worker.join(); // Wait for background worker to finish cleanly
        System.out.println("[Main Thread] Observed active=" + monitor.isProcessingActive()
                + ", total batches=" + monitor.getCompletedBatches());
    }

    // Demonstrates transient behavior via in-memory serialization and deserialization
    private static void runTransientDemo(SecureAccountSession original)
            throws IOException, ClassNotFoundException {
        System.out.println("\n=== 2. Transient Serialization Demo ===");
        original.displaySession("Before Serialization");

        // Serialize object into an in-memory byte array
        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (ObjectOutputStream objOut = new ObjectOutputStream(byteOut)) {
            objOut.writeObject(original);
        }

        // Reconstruct object from the serialized bytes
        SecureAccountSession restored;
        try (ObjectInputStream objIn = new ObjectInputStream(
                new ByteArrayInputStream(byteOut.toByteArray()))) {
            restored = (SecureAccountSession) objIn.readObject();
        }

        // Notice that the transient PIN field resets to null after deserialization
        restored.displaySession("After Deserialization");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Gather user inputs for both keyword demonstrations
        System.out.print("Enter Account Holder Name: ");
        String holder = scanner.nextLine().trim();

        System.out.print("Enter Account Balance (Rs.): ");
        double balance = scanner.nextDouble();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter 4-digit Security PIN (marked transient): ");
        String pin = scanner.nextLine().trim();

        System.out.print("Enter Number of Transaction Batches to Simulate (1-10): ");
        int batches = Math.max(1, Math.min(10, scanner.nextInt()));

        try {
            runVolatileDemo(batches);
            SecureAccountSession session = new SecureAccountSession(holder, balance, pin);
            runTransientDemo(session);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Worker thread was interrupted.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Serialization demo encountered an error: " + e.getMessage());
        }

        scanner.close();
    }
}
