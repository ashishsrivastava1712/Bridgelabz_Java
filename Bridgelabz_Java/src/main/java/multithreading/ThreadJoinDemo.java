/*
 * Program     : Thread Join Demonstration
 * Description : Demonstrates using Thread.join() so the main thread waits for
 *               multiple child worker threads to complete before printing final results.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// Runnable job that prints numbered progress steps for a named batch
class BatchPrinter implements Runnable {

    private final String batchLabel;
    private final int totalSteps;

    // Stores the display label and step count for this worker
    public BatchPrinter(String batchLabel, int totalSteps) {
        this.batchLabel = batchLabel;
        this.totalSteps = totalSteps;
    }

    @Override
    public void run() {
        // Execute each step with a brief pause to show concurrent interleaving
        for (int step = 1; step <= totalSteps; step++) {
            System.out.println(batchLabel + " -> processing item " + step);
            try {
                Thread.sleep(150);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                System.out.println(batchLabel + " interrupted.");
                return;
            }
        }
        System.out.println(batchLabel + " finished all items.");
    }
}

public class ThreadJoinDemo {

    public static void main(String[] args) throws InterruptedException {
        // Instantiate two child threads executing independent printing batches
        Thread firstWorker = new Thread(new BatchPrinter("Thread-A", 4));
        Thread secondWorker = new Thread(new BatchPrinter("Thread-B", 4));

        // Start both child threads concurrently
        System.out.println("Main thread launching child workers...");
        firstWorker.start();
        secondWorker.start();

        // Block main thread until both Thread-A and Thread-B finish execution
        firstWorker.join();
        secondWorker.join();

        // Guaranteed to print only after both joined threads have terminated
        System.out.println("Both child threads completed. Main thread resuming and exiting.");
    }
}
