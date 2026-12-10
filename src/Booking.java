public class Booking {
    private int bookingId;
    private Room room;
    private Guest guest;
    private int nights;

    public Booking(int bookingId, Room room, Guest guest, int nights) {
        this.bookingId = bookingId;
        this.room = room;
        this.guest = guest;
        this.nights = nights;
    }

    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    // Method matching booking1.calculateTotal()
    public double calculateTotal() {
        return room.getPricePerNight() * nights;
    }

    // Method matching booking1.displayInfo()
    public void displayInfo() {
        System.out.println("Booking ID: " + bookingId +
                " | Guest: " + guest.getName() +
                " | Room #" + room.getRoomNumber() +
                " | Nights: " + nights +
                " | Total: " + calculateTotal());
    }
}
