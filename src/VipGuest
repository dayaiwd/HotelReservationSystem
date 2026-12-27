public class VipGuest extends Guest {
    private double discount;

    public VipGuest(int id, String name, String phoneNumber, double discount) {
        super(id, name, phoneNumber);
        setDiscount(discount);
    }

    @Override
    public String getRole() {
        return "VIP Guest";
    }

    @Override
    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        if (discount < 0 || discount > 1) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }
        this.discount = discount;
    }

    @Override
    public String toString() {
        return super.toString() + " | Discount: " + Math.round(discount * 100) + "%";
    }
}
