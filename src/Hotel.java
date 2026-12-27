import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Hotel {
    private final String name;
    private final List<Room> rooms = new ArrayList<>();
    private final List<Guest> guests = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public Hotel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean addRoom(Room room) {
        if (rooms.contains(room)) return false;
        return rooms.add(room);
    }

    public boolean addGuest(Guest guest) {
        if (guests.contains(guest)) return false;
        return guests.add(guest);
    }

    public boolean addBooking(Booking booking) {
        if (bookings.contains(booking)) return false;
        return bookings.add(booking);
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public List<Guest> getGuests() {
        return new ArrayList<>(guests);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public Room findRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public Guest findGuestByName(String guestName) {
        for (Guest guest : guests) {
            if (guest.getName().equalsIgnoreCase(guestName)) {
                return guest;
            }
        }
        return null;
    }

    public List<Room> filterRoomsByType(String type) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getType().equalsIgnoreCase(type)) {
                result.add(room);
            }
        }
        return result;
    }

    public List<Room> filterRoomsByMaxPrice(double maxPrice) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getPricePerNight() <= maxPrice) {
                result.add(room);
            }
        }
        return result;
    }

    public List<Booking> filterBookingsByGuest(Guest guest) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getGuest().equals(guest)) {
                result.add(booking);
            }
        }
        return result;
    }

    public List<Room> sortRoomsByPrice() {
        List<Room> sorted = new ArrayList<>(rooms);
        sorted.sort(Comparator.comparingDouble(Room::getPricePerNight));
        return sorted;
    }

    public List<Guest> sortGuestsByName() {
        List<Guest> sorted = new ArrayList<>(guests);
        sorted.sort(Comparator.comparing(Guest::getName));
        return sorted;
    }

    public List<Booking> sortBookingsByTotal() {
        List<Booking> sorted = new ArrayList<>(bookings);
        sorted.sort(Comparator.comparingDouble(Booking::calculateTotal).reversed());
        return sorted;
    }

    @Override
    public String toString() {
        return "Hotel " + name + " | Rooms: " + rooms.size() +
                " | Guests: " + guests.size() + " | Bookings: " + bookings.size();
    }
}
