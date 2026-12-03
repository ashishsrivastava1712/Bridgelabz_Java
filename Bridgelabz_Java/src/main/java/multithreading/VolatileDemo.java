/*
 * Program     : Volatile Keyword Visibility Demonstration
 * Description : Demonstrates how a volatile boolean flag guarantees cross-thread
 *               memory visibility so a worker thread immediately observes stop signals.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// Background polling worker controlled via a volatile stop flag
class HeartbeatPoller implements Runnable {

    // Volatile guarantees reads and writes go directly through main memory
    private volatile boolean active = true;

    // Signals the worker thread to terminate its loop cleanly
    public void requestStop() {
        active = false;
    }

    @Override
    public void run() {
        long cycles = 0L;
        System.out.println("HeartbeatPoller started and monitoring volatile flag...");

        // Continuously spin while active remains true in main memory
        while (active) {
            cycles++;
        }

        // Reached promptly once another thread sets active = false
        System.out.println("HeartbeatPoller observed stop signal after " + cycles + " cycles.");
    }
}

public class VolatileDemo {

    public static void main(String[] args) throws InterruptedException {
        // Create the polling runnable and launch it in a dedicated worker thread
        HeartbeatPoller poller = new HeartbeatPoller();
        Thread pollerThread = new Thread(poller, "Poller-Thread");
        pollerThread.start();

        // Let the poller run for 1 second before issuing the stop signal
        Thread.sleep(1000);

        System.out.println("Main thread setting volatile flag to false...");
        poller.requestStop();

        // Wait for the worker thread to confirm clean shutdown
        pollerThread.join();
        System.out.println("Main thread verified HeartbeatPoller stopped cleanly.");
    }
}
