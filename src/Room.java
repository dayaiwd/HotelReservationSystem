import java.util.Objects;

public abstract class Room {
    private final int roomNumber;
    private double pricePerNight;

    public Room(int roomNumber, double pricePerNight) {
        this.roomNumber = roomNumber;
        setPricePerNight(pricePerNight);
    }

    public abstract String getType();

    public abstract double calculatePrice(int nights);

    // Getters and Setters
    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "Room #" + roomNumber + " | Type: " + getType() + " | Price per night: " + pricePerNight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room other = (Room) o;
        return roomNumber == other.roomNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomNumber);
    }
}
