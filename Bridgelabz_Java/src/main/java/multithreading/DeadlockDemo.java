/*
 * Program     : Thread Deadlock Demonstration
 * Description : Illustrates a classic circular-wait deadlock where two threads hold
 *               separate intrinsic locks and each waits indefinitely for the other's lock.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// First shared resource with synchronized methods participating in lock ordering
class AccountVault {

    // Acquires AccountVault's monitor first, then attempts to call LedgerBook
    public synchronized void transferOut(LedgerBook ledger) {
        System.out.println(Thread.currentThread().getName()
                + " locked AccountVault, preparing ledger entry...");

        // Pause briefly so the second thread has time to acquire LedgerBook's lock
        try {
            Thread.sleep(100);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }

        System.out.println(Thread.currentThread().getName()
                + " waiting to lock LedgerBook...");
        ledger.recordFinalStep();
    }

    // Synchronized target method that requires AccountVault's monitor
    public synchronized void confirmBalance() {
        System.out.println("AccountVault balance confirmed.");
    }
}

// Second shared resource with synchronized methods acquired in reverse order
class LedgerBook {

    // Acquires LedgerBook's monitor first, then attempts to call AccountVault
    public synchronized void auditEntry(AccountVault vault) {
        System.out.println(Thread.currentThread().getName()
                + " locked LedgerBook, verifying vault balance...");

        // Pause briefly so the first thread holds AccountVault's monitor concurrently
        try {
            Thread.sleep(100);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }

        System.out.println(Thread.currentThread().getName()
                + " waiting to lock AccountVault...");
        vault.confirmBalance();
    }

    // Synchronized target method that requires LedgerBook's monitor
    public synchronized void recordFinalStep() {
        System.out.println("LedgerBook final step recorded.");
    }
}

public class DeadlockDemo {

    public static void main(String[] args) {
        // Instantiate the two shared resources contended by both threads
        AccountVault sharedVault = new AccountVault();
        LedgerBook sharedLedger = new LedgerBook();

        // Thread-1 acquires AccountVault first, then requests LedgerBook
        Thread threadAlpha = new Thread(
                () -> sharedVault.transferOut(sharedLedger), "Thread-Alpha");

        // Thread-2 acquires LedgerBook first, then requests AccountVault
        Thread threadBeta = new Thread(
                () -> sharedLedger.auditEntry(sharedVault), "Thread-Beta");

        System.out.println("Launching threads that acquire locks in opposite orders...");

        // Starting both threads triggers circular wait (deadlock)
        threadAlpha.start();
        threadBeta.start();
    }
}
