/*
 * Program     : Thread Interrupt Demonstration
 * Description : Demonstrates cooperative thread cancellation using interrupt(),
 *               isInterrupted(), and proper InterruptedException handling inside a loop.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// Background job that periodically checks its interrupt status while running
class ReportDownloadJob implements Runnable {

    @Override
    public void run() {
        System.out.println("Report download worker started.");

        // Process 10 sequential chunks unless interrupted prematurely
        for (int chunk = 1; chunk <= 10; chunk++) {
            // Check cooperative cancellation flag before starting the next chunk
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("Interrupt signal detected before chunk " + chunk + ". Stopping.");
                break;
            }

            System.out.println("Downloading chunk " + chunk + " of 10...");

            try {
                // Simulate network I/O wait time between chunks
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                // Sleep clears the interrupt flag, so restore it before exiting gracefully
                System.out.println("Worker interrupted while waiting during chunk " + chunk + ".");
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Report download worker exited cleanly.");
    }
}

public class ThreadInterruptDemo {

    public static void main(String[] args) throws InterruptedException {
        // Create and start the background report download thread
        Thread downloadThread = new Thread(new ReportDownloadJob(), "Download-Worker");
        downloadThread.start();

        // Allow the worker to run for about 2 seconds before requesting cancellation
        Thread.sleep(2000);

        System.out.println("Main thread requesting cancellation via interrupt()...");
        downloadThread.interrupt();

        // Wait until the worker finishes cleanup and terminates
        downloadThread.join();
        System.out.println("Main thread confirmed worker termination.");
    }
}
