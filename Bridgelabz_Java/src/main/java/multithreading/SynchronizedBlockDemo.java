/*
 * Program     : Synchronized Block Demonstration
 * Description : Protects a shared mutable counter against race conditions by using
 *               synchronized blocks guarded by a private final monitor lock object.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// Thread-safe ticket counter using a dedicated private monitor object
class TicketCounter {

    private int issuedTickets = 0;

    // Dedicated private lock prevents external callers from synchronizing on this instance
    private final Object monitorLock = new Object();

    // Safely increments the counter inside a synchronized block
    public void issueOne(String deskName) {
        synchronized (monitorLock) {
            issuedTickets++;
            System.out.println(deskName + " issued ticket #" + issuedTickets);
        }
    }

    // Safely reads the latest counter value under the same monitor lock
    public int getTotalIssued() {
        synchronized (monitorLock) {
            return issuedTickets;
        }
    }
}

public class SynchronizedBlockDemo {

    public static void main(String[] args) throws InterruptedException {
        // Create one shared TicketCounter accessed by two concurrent booking desks
        TicketCounter centralCounter = new TicketCounter();
        int ticketsPerDesk = 5;

        // First thread issues 5 tickets sequentially
        Thread deskOne = new Thread(() -> {
            for (int i = 0; i < ticketsPerDesk; i++) {
                centralCounter.issueOne("Desk-1");
                try {
                    Thread.sleep(30);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Second thread issues 5 tickets concurrently with Desk-1
        Thread deskTwo = new Thread(() -> {
            for (int i = 0; i < ticketsPerDesk; i++) {
                centralCounter.issueOne("Desk-2");
                try {
                    Thread.sleep(30);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Start both booking desk threads
        deskOne.start();
        deskTwo.start();

        // Wait for both desks to finish issuing their allotted tickets
        deskOne.join();
        deskTwo.join();

        // Confirm total issued tickets equals 10 with no duplicate or skipped numbers
        System.out.println("Total tickets issued across all desks: " + centralCounter.getTotalIssued());
    }
}
