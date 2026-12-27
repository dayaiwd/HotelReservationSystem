import java.util.List;

public class Main {
    public static void main(String[] args) {

        Hotel hotel = new Hotel("Astana");

        Room room1 = new StandardRoom(670, 15000);
        Room room2 = new DeluxeRoom(222, 25000, 3000);
        Room room3 = new StandardRoom(105, 12000);
        Room room4 = new DeluxeRoom(301, 32000, 4000);
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);

        Guest guest1 = new Guest(1, "Dayana", "87756907990");
        Guest guest2 = new VipGuest(2, "Amina", "87788210407", 0.10);
        Guest guest3 = new Guest(3, "Timur", "87000000003");
        hotel.addGuest(guest1);
        hotel.addGuest(guest2);
        hotel.addGuest(guest3);

        hotel.addBooking(new Booking(1, room1, guest1, 3));
        hotel.addBooking(new Booking(2, room2, guest2, 2));
        hotel.addBooking(new Booking(3, room4, guest3, 1));
        hotel.addBooking(new Booking(4, room3, guest1, 5));

        System.out.println(hotel);

        printList("ROOMS", hotel.getRooms());
        printList("GUESTS", hotel.getGuests());
        printList("BOOKINGS", hotel.getBookings());

        System.out.println("\n_SEARCHING_");
        System.out.println("Room 222: " + hotel.findRoomByNumber(222));
        System.out.println("Room 999: " + hotel.findRoomByNumber(999));
        System.out.println("Guest 'amina': " + hotel.findGuestByName("amina"));

        printList("FILTER: DELUXE ROOMS", hotel.filterRoomsByType("Deluxe"));
        printList("FILTER: ROOMS UP TO 15000", hotel.filterRoomsByMaxPrice(15000));
        printList("FILTER: BOOKINGS OF DAYANA", hotel.filterBookingsByGuest(guest1));

        printList("SORT: ROOMS BY PRICE", hotel.sortRoomsByPrice());
        printList("SORT: GUESTS BY NAME", hotel.sortGuestsByName());
        printList("SORT: BOOKINGS BY TOTAL (HIGH TO LOW)", hotel.sortBookingsByTotal());

        System.out.println("\n_POLYMORPHISM: PRICE FOR 2 NIGHTS_");
        for (Room room : hotel.getRooms()) {
            System.out.println(room.getType() + " #" + room.getRoomNumber() + ": " + room.calculatePrice(2));
        }

        System.out.println("\n_EQUALS & HASHCODE_");
        Room sameRoom = new StandardRoom(670, 20000);
        System.out.println("room1 == sameRoom: " + (room1 == sameRoom));
        System.out.println("room1.equals(sameRoom): " + room1.equals(sameRoom));
        System.out.println("room1.equals(room2): " + room1.equals(room2));
        System.out.println("Same hashCode: " + (room1.hashCode() == sameRoom.hashCode()));
        System.out.println("Duplicate room added: " + hotel.addRoom(sameRoom));

        System.out.println("\n_ENCAPSULATION_");
        room1.setPricePerNight(18000);
        System.out.println("New price of room 670: " + room1.getPricePerNight());
        try {
            room1.setPricePerNight(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printList(String title, List<?> items) {
        System.out.println("\n_" + title + "_");
        for (Object item : items) {
            System.out.println(item);
        }
    }
}
