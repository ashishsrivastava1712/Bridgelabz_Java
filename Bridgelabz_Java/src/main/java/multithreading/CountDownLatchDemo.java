/*
 * Program     : CountDownLatch Coordination Demonstration
 * Description : Uses CountDownLatch so the main thread pauses until multiple startup
 *               service threads finish initializing and signal completion.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */

import java.util.concurrent.CountDownLatch;

// Simulated startup service that signals a CountDownLatch once ready
class ServiceInitializer implements Runnable {

    private final String serviceName;
    private final long startupDelayMs;
    private final CountDownLatch readinessLatch;

    // Stores service details and the shared CountDownLatch reference
    public ServiceInitializer(String serviceName, long startupDelayMs, CountDownLatch readinessLatch) {
        this.serviceName = serviceName;
        this.startupDelayMs = startupDelayMs;
        this.readinessLatch = readinessLatch;
    }

    @Override
    public void run() {
        try {
            System.out.println("Starting " + serviceName + "...");
            // Simulate initialization work such as loading config or opening sockets
            Thread.sleep(startupDelayMs);
            System.out.println(serviceName + " is UP and ready.");
        } catch (InterruptedException ex) {
            // Preserve interrupt status if the thread is interrupted during startup
            Thread.currentThread().interrupt();
            System.out.println(serviceName + " initialization interrupted.");
        } finally {
            // Always decrement the latch in finally so awaiting threads never hang
            readinessLatch.countDown();
        }
    }
}

public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        // Initialize latch count to match the number of background services
        int totalServices = 3;
        CountDownLatch startupLatch = new CountDownLatch(totalServices);

        // Create and start three independent initialization threads
        Thread dbThread = new Thread(
                new ServiceInitializer("DatabasePool", 400, startupLatch));
        Thread cacheThread = new Thread(
                new ServiceInitializer("CacheEngine", 700, startupLatch));
        Thread authThread = new Thread(
                new ServiceInitializer("AuthService", 550, startupLatch));

        dbThread.start();
        cacheThread.start();
        authThread.start();

        System.out.println("Main thread waiting for all " + totalServices + " services...");

        // Block main thread until the latch count drops from 3 to 0
        startupLatch.await();

        // Proceed only after every worker thread has called countDown()
        System.out.println("All services initialized. Application is now accepting traffic!");
    }
}
