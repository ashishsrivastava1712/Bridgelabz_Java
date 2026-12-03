/*
 * Program     : Thread-Safe Appending Using StringBuffer
 * Description : Demonstrates StringBuffer synchronization by spawning multiple
 *               worker threads that concurrently append characters without data loss.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class ThreadSafeAppendBuffer {

    public static void main(String[] args) throws InterruptedException {
        // Shared thread-safe StringBuffer accessed by concurrent workers
        final StringBuffer sharedLog = new StringBuffer();
        final int writesPerWorker = 1000;

        // First worker appends 'A' 1000 times
        Runnable workerOneTask = () -> {
            for (int step = 0; step < writesPerWorker; step++) {
                sharedLog.append('A');
            }
        };

        // Second worker appends 'B' 1000 times
        Runnable workerTwoTask = () -> {
            for (int step = 0; step < writesPerWorker; step++) {
                sharedLog.append('B');
            }
        };

        // Create and launch both worker threads simultaneously
        Thread threadOne = new Thread(workerOneTask, "Appender-1");
        Thread threadTwo = new Thread(workerTwoTask, "Appender-2");
        threadOne.start();
        threadTwo.start();

        // Wait for both threads to finish all appends
        threadOne.join();
        threadTwo.join();

        // Count occurrences of each character to verify zero lost updates
        int countA = 0;
        int countB = 0;
        for (int i = 0; i < sharedLog.length(); i++) {
            if (sharedLog.charAt(i) == 'A') {
                countA++;
            } else if (sharedLog.charAt(i) == 'B') {
                countB++;
            }
        }

        // Report expected versus observed buffer length
        int expectedTotal = writesPerWorker * 2;
        System.out.println("Expected Length : " + expectedTotal);
        System.out.println("Actual Length   : " + sharedLog.length());
        System.out.println("Count of 'A'    : " + countA + ", Count of 'B': " + countB);
        System.out.println("Thread-Safe?    : " + (sharedLog.length() == expectedTotal));
    }
}
