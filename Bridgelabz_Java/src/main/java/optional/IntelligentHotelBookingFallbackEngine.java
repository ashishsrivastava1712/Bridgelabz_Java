/*
 * Program     : Intelligent Hotel Booking Fallback Engine
 * Description : Travel booking engine that evaluates a customer's preferred hotel and falls back
 *               to alternative hotels matching budget, rating, and room availability using
 *               Optional, map(), flatMap(), filter(), or(), orElseGet(), and Stream API.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class IntelligentHotelBookingFallbackEngine {

    // Represents a hotel listing in the booking platform
    static class StayProperty {
        private final String hotelCode;
        private final String hotelName;
        private final String city;
        private final double ratePerNight;
        private final double guestRating;
        private final int availableRooms;

        public StayProperty(String hotelCode, String hotelName, String city,
                            double ratePerNight, double guestRating, int availableRooms) {
            this.hotelCode = hotelCode;
            this.hotelName = hotelName;
            this.city = city;
            this.ratePerNight = ratePerNight;
            this.guestRating = guestRating;
            this.availableRooms = availableRooms;
        }

        public String getHotelCode() {
            return hotelCode;
        }

        public String getHotelName() {
            return hotelName;
        }

        public String getCity() {
            return city;
        }

        public double getRatePerNight() {
            return ratePerNight;
        }

        public double getGuestRating() {
            return guestRating;
        }

        public int getAvailableRooms() {
            return availableRooms;
        }

        // Checks whether this property satisfies strict customer criteria
        public boolean satisfies(BookingCriteria criteria) {
            return city.equalsIgnoreCase(criteria.getCity())
                    && availableRooms >= criteria.getRoomsNeeded()
                    && ratePerNight <= criteria.getMaxBudget()
                    && guestRating >= criteria.getMinRating();
        }

        // Checks relaxed criteria (within 15% budget stretch and slightly lower rating)
        public boolean satisfiesRelaxed(BookingCriteria criteria) {
            return city.equalsIgnoreCase(criteria.getCity())
                    && availableRooms >= criteria.getRoomsNeeded()
                    && ratePerNight <= criteria.getMaxBudget() * 1.15;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s (%s) | Rs. %.2f/night | Rating: %.1f | Rooms Free: %d",
                    hotelCode, hotelName, city, ratePerNight, guestRating, availableRooms);
        }
    }

    // Encapsulates a customer's hotel search requirements
    static class BookingCriteria {
        private final String city;
        private final String preferredHotelName; // Optional preference
        private final double maxBudget;
        private final double minRating;
        private final int roomsNeeded;

        public BookingCriteria(String city, String preferredHotelName,
                               double maxBudget, double minRating, int roomsNeeded) {
            this.city = city;
            this.preferredHotelName = preferredHotelName;
            this.maxBudget = maxBudget;
            this.minRating = minRating;
            this.roomsNeeded = roomsNeeded;
        }

        public String getCity() {
            return city;
        }

        public Optional<String> getPreferredHotelName() {
            return Optional.ofNullable(preferredHotelName)
                    .map(String::trim)
                    .filter(name -> !name.isEmpty());
        }

        public double getMaxBudget() {
            return maxBudget;
        }

        public double getMinRating() {
            return minRating;
        }

        public int getRoomsNeeded() {
            return roomsNeeded;
        }
    }

    // Manages hotel inventory and multi-tier fallback booking resolution
    static class HotelInventory {
        private final List<StayProperty> properties = new ArrayList<>();

        public void registerHotel(StayProperty property) {
            if (property != null) {
                properties.add(property);
            }
        }

        // Looks up the customer's preferred hotel in the target city and validates suitability
        public Optional<StayProperty> findPreferredMatch(BookingCriteria criteria) {
            return criteria.getPreferredHotelName()
                    .flatMap(prefName -> properties.stream()
                            .filter(h -> h.getHotelName().equalsIgnoreCase(prefName))
                            .filter(h -> h.satisfies(criteria))
                            .findFirst());
        }

        // Finds the highest-rated strict alternative within budget in the same city
        public Optional<StayProperty> findStrictAlternative(BookingCriteria criteria) {
            return properties.stream()
                    .filter(h -> h.satisfies(criteria))
                    .max(Comparator.comparingDouble(StayProperty::getGuestRating)
                            .thenComparing(Comparator.comparingDouble(StayProperty::getRatePerNight).reversed()));
        }

        // Finds the lowest-cost relaxed alternative when strict alternatives are unavailable
        public Optional<StayProperty> findRelaxedAlternative(BookingCriteria criteria) {
            return properties.stream()
                    .filter(h -> h.satisfiesRelaxed(criteria))
                    .min(Comparator.comparingDouble(StayProperty::getRatePerNight));
        }

        // Chains preferred -> strict alternative -> relaxed alternative via Optional.or()
        public Optional<StayProperty> resolveBestBooking(BookingCriteria criteria) {
            return findPreferredMatch(criteria)
                    .or(() -> findStrictAlternative(criteria))
                    .or(() -> findRelaxedAlternative(criteria));
        }

        // Produces a readable booking confirmation or waitlist fallback message via orElseGet()
        public String createBookingSummary(BookingCriteria criteria) {
            Optional<StayProperty> preferred = findPreferredMatch(criteria);
            if (preferred.isPresent()) {
                return "CONFIRMED (Preferred Match): " + preferred.get();
            }

            return findStrictAlternative(criteria)
                    .map(h -> "CONFIRMED (Strict Fallback): " + h)
                    .or(() -> findRelaxedAlternative(criteria)
                            .map(h -> "PROPOSED (Relaxed Budget/Rating Fallback): " + h))
                    .orElseGet(() -> "WAITLISTED: No hotels with " + criteria.getRoomsNeeded()
                            + " room(s) available in " + criteria.getCity() + " near Rs. "
                            + String.format("%.2f", criteria.getMaxBudget()) + ".");
        }
    }

    // Seeds hotels across multiple cities for immediate testing
    private static void seedHotels(HotelInventory inventory) {
        inventory.registerHotel(new StayProperty("HTL-01", "Grand Marina", "Mumbai", 8500.0, 4.7, 0));
        inventory.registerHotel(new StayProperty("HTL-02", "Sea Breeze Residency", "Mumbai", 6200.0, 4.4, 5));
        inventory.registerHotel(new StayProperty("HTL-03", "Harbor Crest Inn", "Mumbai", 7800.0, 4.6, 3));
        inventory.registerHotel(new StayProperty("HTL-04", "Emerald Courtyard", "Bengaluru", 5400.0, 4.5, 4));
        inventory.registerHotel(new StayProperty("HTL-05", "TechPark Suites", "Bengaluru", 4100.0, 4.1, 6));
        inventory.registerHotel(new StayProperty("HTL-06", "Pink City Heritage", "Jaipur", 4900.0, 4.8, 2));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelInventory inventory = new HotelInventory();
        seedHotels(inventory);

        System.out.println("=== Intelligent Hotel Booking Fallback Engine ===");
        System.out.print("How many additional hotels do you want to register? ");
        int extra = Integer.parseInt(scanner.nextLine().trim());

        // Allow adding extra properties dynamically
        for (int i = 1; i <= extra; i++) {
            System.out.println("\n--- Hotel #" + i + " ---");
            System.out.print("Hotel Code      : ");
            String code = scanner.nextLine().trim();
            System.out.print("Hotel Name      : ");
            String name = scanner.nextLine().trim();
            System.out.print("City            : ");
            String city = scanner.nextLine().trim();
            System.out.print("Rate per Night  : ");
            double rate = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Guest Rating    : ");
            double rating = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Available Rooms : ");
            int rooms = Integer.parseInt(scanner.nextLine().trim());

            inventory.registerHotel(new StayProperty(code, name, city, rate, rating, rooms));
        }

        // Capture customer booking request
        System.out.println("\n--- Enter Booking Request ---");
        System.out.print("Destination City (e.g., Mumbai, Bengaluru) : ");
        String city = scanner.nextLine().trim();
        System.out.print("Preferred Hotel Name (or press Enter)      : ");
        String preferredHotel = scanner.nextLine().trim();
        System.out.print("Maximum Nightly Budget (Rs.)               : ");
        double maxBudget = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Minimum Guest Rating (e.g., 4.2)           : ");
        double minRating = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Rooms Required                             : ");
        int roomsNeeded = Integer.parseInt(scanner.nextLine().trim());

        BookingCriteria criteria = new BookingCriteria(city, preferredHotel, maxBudget, minRating, roomsNeeded);

        System.out.println("\n--- Booking Decision ---");
        System.out.println(inventory.createBookingSummary(criteria));

        // Show total estimated cost if any hotel was resolved
        inventory.resolveBestBooking(criteria).ifPresent(selected -> {
            double totalCost = selected.getRatePerNight() * criteria.getRoomsNeeded();
            System.out.printf("Estimated One-Night Total (%d room(s)): Rs. %.2f%n",
                    criteria.getRoomsNeeded(), totalCost);
        });

        scanner.close();
    }
}
