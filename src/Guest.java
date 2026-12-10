public class Guest {
    private int guestId;
    private String name;
    private String phoneNumber;

    // Constructor
    public Guest(int guestId, String name, String phoneNumber) {
        this.guestId = guestId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Display method
    public void displayInfo() {
        System.out.println("Guest ID: " + guestId + " | Name: " + name + " | Phone: " + phoneNumber);
    }
}