public class Guest extends Person {

    // Constructor
    public Guest(int id, String name, String phoneNumber) {
        super(id, name, phoneNumber);
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    public double getDiscount() {
        return 0;
    }
}
