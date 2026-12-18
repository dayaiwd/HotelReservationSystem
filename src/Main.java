public class Main {
    public static void main(String[] args) {

        Room room1 = new Room(670, "Standard", 15000);
        Room room2 = new Room(222, "Deluxe", 25000);

        Guest guest1 = new Guest(1, "Dayana", "87756907990");
        Guest guest2 = new Guest(2, "Amina", "87788210407");

        Booking booking1 = new Booking(1, room1, guest1, 3);
        Booking booking2 = new Booking(2, room2, guest2, 2);

        System.out.println("_ROOMS_");
        room1.displayInfo();
        room2.displayInfo();

        System.out.println("\n_GUESTS_");
        guest1.displayInfo();
        guest2.displayInfo();

        System.out.println("\n_BOOKINGS_");
        booking1.displayInfo();
        booking2.displayInfo();

        // Using Setters and Getters
        System.out.println("\n_UPDATING VIA SETTERS & GETTERS_");
        room1.setPricePerNight(18000);
        guest1.setPhoneNumber("87754786554");
        guest2.setGuestId(10);
        guest2.setName("Alina");
        booking2.setNights(4);

        System.out.println("Updated Room " + room1.getRoomNumber() + " price: " + room1.getPricePerNight());
        System.out.println("Updated Guest " + guest1.getName() + " phone: " + guest1.getPhoneNumber());
        System.out.println("Updated Guest ID: " + guest2.getGuestId() + ", New Name: " + guest2.getName());
        System.out.println("Updated Booking #" + booking2.getBookingId() + " nights: " + booking2.getNights());

        // Comparing multiple objects
        System.out.println("\n_COMPARISON_");
        if (booking1.calculateTotal() > booking2.calculateTotal()) {
            System.out.println("Booking 1 is more expensive.");
        } else if (booking1.calculateTotal() < booking2.calculateTotal()) {
            System.out.println("Booking 2 is more expensive.");
        } else {
            System.out.println("Both bookings have the same price.");
        }
    }
}
