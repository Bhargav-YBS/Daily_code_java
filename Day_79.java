import java.util.*;
class TravelBooking {

    // Search flights
    void searchFlights(String source, String destination) {
        System.out.println("\nAvailable Flights:");
        System.out.println("Flight 101: " + source + " to " + destination);
        System.out.println("Flight 102: " + source + " to " + destination);
    }

    // Search hotels
    void searchHotels(String city) {
        System.out.println("\nAvailable Hotels in " + city + ":");
        System.out.println("1. Hotel Sunrise");
        System.out.println("2. Hotel Grand");
    }

    // Book reservation
    void bookReservation(String name, String type) {
        System.out.println("\nReservation booked successfully!");
        System.out.println("Name: " + name);
        System.out.println("Booking Type: " + type);
    }

    // Cancel reservation
    void cancelReservation(int bookingId) {
        System.out.println("\nReservation " + bookingId +
                           " cancelled successfully!");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TravelBooking obj = new TravelBooking();
        System.out.print("Enter source: ");
        String source = sc.nextLine();
        System.out.print("Enter destination: ");
        String destination = sc.nextLine();
        obj.searchFlights(source, destination);
        System.out.print("\nEnter city for hotel search: ");
        String city = sc.nextLine();
        obj.searchHotels(city);
        System.out.print("\nEnter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter booking type (Flight/Hotel): ");
        String type = sc.nextLine();
        obj.bookReservation(name, type);
        System.out.print("\nEnter booking ID to cancel: ");
        int id = sc.nextInt();
        obj.cancelReservation(id);
        sc.close();
    }
}
