package smartparkings;


public class Reservation implements Payable {
    
    private final int RESERVATION_ID;
    private User user;
    private ParkingSlot slot;
    private int reservedHours;
    private boolean isActive;
    private static int count;

    
    public Reservation() {
        this(null, null, 0);
    }


    public Reservation(User user, ParkingSlot slot, int hours) throws IllegalArgumentException {
        this.RESERVATION_ID = generateId();
        this.user = user;
        this.slot = slot;
        setReservedHours(hours);
        this.isActive = true;
        count++;
    }
    // Generates a random reseravtion ID between 1000 and 9999.
    private int generateId() {
        int min = 1000;
        int max = 9999;
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    public int getReservationId() { return RESERVATION_ID; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public ParkingSlot getSlot() { return slot; }
    public void setSlot(ParkingSlot slot) { this.slot = slot; }

    public int getReservedHours() { return reservedHours; }
    
    public void setReservedHours(int hours) {
        if (hours < 0) throw new IllegalArgumentException("Reserved hours cannot be negative");
        this.reservedHours = hours;
    }

    public boolean isActive() { return isActive; }
    public void setActive(boolean isActive) { this.isActive = isActive; }

    public static int getCount() { return count; }
    public static void setCount(int count) { Reservation.count = count; }
    // Calculates the reservation fee by using the vehicles payFee method, Returns 0 if there is no slot or vehicle.
    @Override
    public double payFee() {
        if (slot == null || slot.getVehicle() == null) {
            return 0;
        }
        return slot.getVehicle().payFee();
    }
    // Confirms the reservation only if the slot is exists and already has a vehicle assigned to it. 
    public void confirmReservation() {
        if (slot != null && slot.getVehicle() != null) {
            this.isActive = true;
            System.out.println("Success: Slot " + slot.getSlotNumber() + " is reserved");
        } else {
            System.out.println("Error: Slot is not occupied by a vehicle.");
        }
    }
    // Cancels the reservation by changing its active status to false.
    public void cancelReservation() {
        this.isActive = false;
        if (slot != null) {
            System.out.println("Reservation for slot " + slot.getSlotNumber() + " has been cancelled.");
        }
    }

    @Override
    public String toString() {
        String userName = (user == null) ? "N/A" : user.getName();
        int slotNum     = (slot == null) ? 0 : slot.getSlotNumber();
        return String.format("Reservation ID: %d\nUser: %s\nSlot: %d\nReserved Hours: %d\nActive: %b\nFee: %.2f",
            RESERVATION_ID, userName, slotNum, reservedHours, isActive, payFee());
    }
}
