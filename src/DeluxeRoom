public class DeluxeRoom extends Room {
    private double breakfastPrice;

    public DeluxeRoom(int roomNumber, double pricePerNight, double breakfastPrice) {
        super(roomNumber, pricePerNight);
        setBreakfastPrice(breakfastPrice);
    }

    public double getBreakfastPrice() {
        return breakfastPrice;
    }

    public void setBreakfastPrice(double breakfastPrice) {
        if (breakfastPrice < 0) {
            throw new IllegalArgumentException("Breakfast price cannot be negative");
        }
        this.breakfastPrice = breakfastPrice;
    }

    @Override
    public String getType() {
        return "Deluxe";
    }

    @Override
    public double calculatePrice(int nights) {
        return (getPricePerNight() + breakfastPrice) * nights;
    }

    @Override
    public String toString() {
        return super.toString() + " | Breakfast: " + breakfastPrice;
    }
}
