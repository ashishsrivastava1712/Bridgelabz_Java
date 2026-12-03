/*
 * Program     : Average Marks
 * Description : Implements Average Marks as part of JavaProgrammingElements practice exercises.
 *               The program processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
// Defines AverageMarks class logic and operations
class AverageMarks {
    // Entry point of the program
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = totalMarks / 3.0; 
        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}
