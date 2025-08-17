import java.util.Scanner;
import java.util.Random;

class CabBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static boolean cabBooked = false;
    static String pickup, drop;
    static double fare;

    // Book a cab
    public static void bookCab() {
        if (cabBooked) {
            System.out.println("🚖 You already have a cab booked!");
            return;
        }

        System.out.print("Enter Pickup Location: ");
        pickup = sc.nextLine();
        System.out.print("Enter Drop Location: ");
        drop = sc.nextLine();

        int distance = rand.nextInt(20) + 1; // random 1-20 km
        fare = distance * 10; // ₹10 per km

        System.out.println("\n📍 Pickup: " + pickup);
        System.out.println("🏁 Drop: " + drop);
        System.out.println("📏 Distance: " + distance + " km");
        System.out.println("💰 Fare: ₹" + fare);

        cabBooked = true;
        System.out.println("✅ Cab Booked Successfully!\n");
    }

    // Cancel booking
    public static void cancelBooking() {
        if (!cabBooked) {
            System.out.println("⚠️ No cab is booked yet!");
        } else {
            cabBooked = false;
            System.out.println("❌ Cab booking has been cancelled.\n");
        }
    }

    // View booking details
    public static void viewBooking() {
        if (!cabBooked) {
            System.out.println("⚠️ No active cab booking!");
        } else {
            System.out.println("\n🚖 Booking Details:");
            System.out.println("📍 Pickup: " + pickup);
            System.out.println("🏁 Drop: " + drop);
            System.out.println("💰 Fare: ₹" + fare + "\n");
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("=== CAB BOOKING SYSTEM ===");
            System.out.println("1. Book a Cab");
            System.out.println("2. View Booking");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: bookCab(); break;
                case 2: viewBooking(); break;
                case 3: cancelBooking(); break;
                case 4: System.out.println("👋 Thank you for using Cab Booking System!"); break;
                default: System.out.println("⚠️ Invalid choice, try again!");
            }
        } while (choice != 4);
    }
}
