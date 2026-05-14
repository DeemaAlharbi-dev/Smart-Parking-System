package smartparkings;

public class User {

   private final String USER_ID;
    private String name;
    private String location;
    private final String USER_REFERENCE;

   
    public User() {
        this("", "", "");
    }

    public User(String userId, String name, String location) {
        this.USER_ID = userId;
        setName(name);
        setLocation(location);
        this.USER_REFERENCE = generateUserRef();
    }

    public String getUserId() { return USER_ID; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name.trim(); }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location.trim(); }

    public String getUserRef() { return USER_REFERENCE;}

    // Generates a user reference using the first two letters of the name and the last two characters of the user id. 
    private String generateUserRef() {
        String namePart = "";
        if (name != null && name.length() >= 2) {
            namePart = name.substring(0, 2);
        }
        String idPart = "";
        if (USER_ID != null && USER_ID.length() >= 2) {
            idPart = USER_ID.substring(USER_ID.length() - 2);
        }
        return (namePart + idPart).toUpperCase();
    }
    // Prints all parking slots that do not currently have a vehicle assigned to them. 
    public void viewAvailableSlots(ParkingLot lot) {
        ParkingSlot[] allSlots = lot.getSlots();
        System.out.println("Available Slots: ");
        for (int i = 0; i < allSlots.length; i++) {
            if (allSlots[i].getVehicle() == null) {
                System.out.println("Slot number: " + allSlots[i].getSlotNumber());
            }
        }
    }
   // Shows a message that the user is requesting to reserve the selected parking slot. 
    public void reserveSlot(ParkingSlot slot) {
        System.out.println(name + " is requesting to reserve slot: " + slot.getSlotNumber());
    }

    @Override
    public String toString() {
        return String.format("User ID: %s\nUser Ref: %s\nName: %s\nLocation: %s",
            USER_ID, USER_REFERENCE, name, location);
    }
}


