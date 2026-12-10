public class Main {
    public static void main(String[] args) {

        Room room1 = new Room(101, "Standard", 15000);
        Room room2 = new Room(202, "Deluxe", 25000);

        Guest guest1 = new Guest(1, "Dana", "87011111111");
        Guest guest2 = new Guest(2, "Ali", "87022222222");

        Booking booking1 = new Booking(1, room1, guest1, 3);
        Booking booking2 = new Booking(2, room2, guest2, 2);

        System.out.println("=== ROOMS ===");
        room1.displayInfo();
        room2.displayInfo();

        System.out.println("\n=== GUESTS ===");
        guest1.displayInfo();
        guest2.displayInfo();

        System.out.println("\n=== BOOKINGS ===");
        booking1.displayInfo();
        booking2.displayInfo();

        // Using Setters and Getters
        System.out.println("\n=== UPDATING VIA SETTERS & GETTERS ===");
        room1.setPricePerNight(18000);
        guest1.setPhoneNumber("87779998877");
        guest2.setGuestId(10);
        guest2.setName("Alex");
        booking2.setNights(4);

        System.out.println("Updated Room " + room1.getRoomNumber() + " price: " + room1.getPricePerNight());
        System.out.println("Updated Guest " + guest1.getName() + " phone: " + guest1.getPhoneNumber());
        System.out.println("Updated Guest ID: " + guest2.getGuestId() + ", New Name: " + guest2.getName());
        System.out.println("Updated Booking #" + booking2.getBookingId() + " nights: " + booking2.getNights());

        // Comparing multiple objects
        System.out.println("\n=== COMPARISON ===");
        if (booking1.calculateTotal() > booking2.calculateTotal()) {
            System.out.println("Booking 1 is more expensive.");
        } else if (booking1.calculateTotal() < booking2.calculateTotal()) {
            System.out.println("Booking 2 is more expensive.");
        } else {
            System.out.println("Both bookings have the same price.");
        }
    }
}