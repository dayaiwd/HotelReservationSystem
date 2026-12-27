import java.util.Objects;

public class Booking {
    private final int bookingId;
    private Room room;
    private Guest guest;
    private int nights;

    public Booking(int bookingId, Room room, Guest guest, int nights) {
        this.bookingId = bookingId;
        setRoom(room);
        setGuest(guest);
        setNights(nights);
    }

    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Booking must have a room");
        }
        this.room = room;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Booking must have a guest");
        }
        this.guest = guest;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Nights must be positive");
        }
        this.nights = nights;
    }

    // Method matching booking1.calculateTotal()
    public double calculateTotal() {
        return room.calculatePrice(nights) * (1 - guest.getDiscount());
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
                " | Guest: " + guest.getName() +
                " | Room #" + room.getRoomNumber() +
                " | Nights: " + nights +
                " | Total: " + calculateTotal();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking)) return false;
        Booking other = (Booking) o;
        return bookingId == other.bookingId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }
}
