/*
 * Program     : Thread Priority Demonstration
 * Description : Assigns MIN_PRIORITY, NORM_PRIORITY, and MAX_PRIORITY to three
 *               concurrent threads and logs their priority levels during execution.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

// Worker task that reports its own name and configured scheduling priority
class PriorityWorker implements Runnable {

    private final String roleName;

    // Initializes the task with a descriptive role label
    public PriorityWorker(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public void run() {
        Thread activeThread = Thread.currentThread();

        // Print several iterations showing the thread's assigned priority hint
        for (int cycle = 1; cycle <= 3; cycle++) {
            System.out.println(roleName
                    + " [Name=" + activeThread.getName()
                    + ", Priority=" + activeThread.getPriority()
                    + "] - step " + cycle);

            // Yield briefly so the scheduler may interleave other threads
            Thread.yield();
        }
    }
}

public class ThreadPriorityDemo {

    public static void main(String[] args) throws InterruptedException {
        // Create three threads representing different urgency levels
        Thread lowThread = new Thread(new PriorityWorker("Background-Archiver"), "Low-Thread");
        Thread normalThread = new Thread(new PriorityWorker("Standard-Handler"), "Norm-Thread");
        Thread highThread = new Thread(new PriorityWorker("Realtime-Monitor"), "High-Thread");

        // Configure standard Java thread priority constants (1, 5, and 10)
        lowThread.setPriority(Thread.MIN_PRIORITY);
        normalThread.setPriority(Thread.NORM_PRIORITY);
        highThread.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Starting threads with MIN (1), NORM (5), and MAX (10) priorities...");
        System.out.println("(Actual execution order depends on the underlying OS scheduler.)");

        // Launch all three threads concurrently
        lowThread.start();
        normalThread.start();
        highThread.start();

        // Wait for all three threads to complete before ending main
        lowThread.join();
        normalThread.join();
        highThread.join();

        System.out.println("All priority demo threads have completed.");
    }
}
