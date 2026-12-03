/*
 * Program     : Time Zone
 * Description : /*
 *               Problem 14: Time Zones and ZonedDateTime Write a program that displays the current
 *               time in different time zones:
 *               ➢ GMT (Greenwich Mean Time)
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.time.*;

// Defines TimeZone class logic and operations
public class TimeZone {
    // Entry point of the program
    public static void main(String args[]) {
        TimeZone obj = new TimeZone();
        obj.displayTime();
    }
    // Performs display time logic
    public void displayTime() {
        ZonedDateTime gmt = ZonedDateTime.now(ZoneId.of("GMT")); //Getting the current time in GMT
        ZonedDateTime ist = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")); //Getting the current time in IST
        ZonedDateTime pst = ZonedDateTime.now(ZoneId.of("America/New_York")); //Getting the current time in PST
        System.out.println("GMT: " + gmt);
        System.out.println("IST: " + ist);
        System.out.println("PST: " + pst);
    }
}
