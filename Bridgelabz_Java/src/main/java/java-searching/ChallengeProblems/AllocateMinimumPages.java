/*
 * Program     : Allocate Minimum Number of Pages
 * Description : Solves the classic book allocation problem using Binary Search on the answer
 *               space [max(pages), sum(pages)] to minimize the maximum number of contiguous
 *               book pages assigned to any student.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;

public class AllocateMinimumPages {

    // Verifies whether all books can be partitioned among at most studentLimit students within pageCap
    private static boolean canAllocateWithinLimit(int[] bookPages, int studentLimit, int pageCap) {
        int studentsUsed = 1;
        int currentLoad = 0;

        for (int pages : bookPages) {
            if (currentLoad + pages <= pageCap) {
                currentLoad += pages;
            } else {
                // Assign this book to the next student
                studentsUsed++;
                currentLoad = pages;
                if (studentsUsed > studentLimit) {
                    return false;
                }
            }
        }
        return true;
    }

    // Finds the smallest feasible maximum pages per student using binary search on answer
    public static int minimizeMaxPages(int[] bookPages, int studentCount) {
        // Allocation is impossible if there are more students than books
        if (bookPages == null || studentCount <= 0 || studentCount > bookPages.length) {
            return -1;
        }

        int lowerBound = 0;
        int upperBound = 0;
        // Lower bound is the thickest single book; upper bound is all books given to one student
        for (int pages : bookPages) {
            lowerBound = Math.max(lowerBound, pages);
            upperBound += pages;
        }

        int optimalCap = upperBound;
        while (lowerBound <= upperBound) {
            int candidateCap = lowerBound + (upperBound - lowerBound) / 2;
            if (canAllocateWithinLimit(bookPages, studentCount, candidateCap)) {
                // Feasible allocation found; try lowering the maximum load further
                optimalCap = candidateCap;
                upperBound = candidateCap - 1;
            } else {
                // Too tight; raise the allowed page cap per student
                lowerBound = candidateCap + 1;
            }
        }
        return optimalCap;
    }

    public static void main(String[] args) {
        int[] shelfPages = { 12, 34, 67, 90 };
        int students = 2;

        int minMaxPages = minimizeMaxPages(shelfPages, students);
        System.out.println("Book Pages : " + Arrays.toString(shelfPages));
        System.out.println("Students   : " + students);
        System.out.println("Minimum Possible Maximum Pages: " + minMaxPages);
    }
}
