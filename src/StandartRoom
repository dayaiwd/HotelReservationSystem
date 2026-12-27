public class StandardRoom extends Room {

    public StandardRoom(int roomNumber, double pricePerNight) {
        super(roomNumber, pricePerNight);
    }

    @Override
    public String getType() {
        return "Standard";
    }

    @Override
    public double calculatePrice(int nights) {
        return getPricePerNight() * nights;
    }
}
