/*
 * Program     : Simple Threaded Counter
 * Description : Problem Statement 1: "Simple Threaded Counter
 *               Background:
 *               You are tasked with creating a simple threaded counter program that counts from 1 to a
 *               specified limit concurrently using multiple threads.
 * Author      : Ashish Srivastava
 * Date        : 28/10/2026
 */
import java.util.Scanner;

class Counter {
    private int count = 1;
    private final int limit;
    private final int totalThreads;
    public Counter(int limit, int totalThreads) { //Parameterized Constructor
        this.limit = limit;
        this.totalThreads = totalThreads;
    }
    public synchronized void printCount(int threadId) {
        while (count <= limit) {
            // Assign numbers to threads in round-robin order
            if ((count - 1) % totalThreads == threadId) {
                System.out.println("Thread " + (threadId + 1) + ": " + count);
                count++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) { //catching the exception
                    Thread.currentThread().interrupt(); //interrupting the current thread
                    return;
                }
            }
        }
        notifyAll(); //notifying all the threads
    }
}
public class SimpleThreadedCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter counting limit: ");
            int limit = scanner.nextInt();
            if (limit < 1) {
                System.out.println("Limit must be a positive integer.");
                return;
            }
            int totalThreads = 3;
            Counter counter = new Counter(limit, totalThreads);
            Thread[] threads = new Thread[totalThreads];
            for (int i = 0; i < totalThreads; i++) {
                final int threadId = i;
                threads[i] = new Thread(
                        () -> counter.printCount(threadId)
                );
                threads[i].start();
            }
            for (Thread thread : threads) {
                thread.join();
            }
            System.out.println("Counting completed.");
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        } finally {
            scanner.close();
        }
    }
}
