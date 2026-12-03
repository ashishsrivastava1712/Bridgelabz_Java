/*
 * Program     : Atomic Counter Demonstration
 * Description : Demonstrates lock-free, thread-safe increments using AtomicInteger
 *               shared across concurrent worker threads without losing any updates.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

import java.util.concurrent.atomic.AtomicInteger;

// Runnable task that atomically increments a shared counter a fixed number of times
class IncrementWorker implements Runnable {

    private final AtomicInteger sharedHits;
    private final int iterations;

    // Initializes the worker with a reference to the shared AtomicInteger and loop count
    public IncrementWorker(AtomicInteger sharedHits, int iterations) {
        this.sharedHits = sharedHits;
        this.iterations = iterations;
    }

    @Override
    public void run() {
        // Perform atomic compare-and-swap increments without explicit locking
        for (int step = 0; step < iterations; step++) {
            sharedHits.incrementAndGet();
        }
        System.out.println(Thread.currentThread().getName()
                + " completed " + iterations + " atomic increments.");
    }
}

public class AtomicCounterDemo {

    public static void main(String[] args) throws InterruptedException {
        // Shared lock-free counter starting at zero
        AtomicInteger pageHitCounter = new AtomicInteger(0);
        int incrementsPerWorker = 1000;

        // Create two worker threads sharing the exact same AtomicInteger instance
        Thread workerOne = new Thread(
                new IncrementWorker(pageHitCounter, incrementsPerWorker), "Worker-1");
        Thread workerTwo = new Thread(
                new IncrementWorker(pageHitCounter, incrementsPerWorker), "Worker-2");

        // Launch both threads concurrently
        workerOne.start();
        workerTwo.start();

        // Wait until both threads finish all increments before reading the final sum
        workerOne.join();
        workerTwo.join();

        // Verify the final value equals 2000 with zero race-condition losses
        System.out.println("Expected total hits : " + (incrementsPerWorker * 2));
        System.out.println("Observed total hits : " + pageHitCounter.get());
    }
}
