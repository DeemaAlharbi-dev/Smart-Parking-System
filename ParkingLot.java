package smartparkings;

public class ParkingLot {
    
    private ParkingSlot[] slots;
    private String lotName;
    public ParkingLot() {
        this("",new ParkingSlot[0]);
    }

    public ParkingLot(String lotName, ParkingSlot[] slots) {
        setLotName(lotName);
        this.slots = slots;
    }

    public String getLotName() { return lotName; }

    public void setLotName(String lotName) {
        this.lotName = lotName.trim();
    }

    public ParkingSlot[] getSlots() { return slots; }

    public void setSlots(ParkingSlot[] slots ) {
        this.slots = slots;
    }

     // Displays the parking lot information and all available parking slots
   public void displayInfo() {
    System.out.println("Lot Name info:\n" + lotName);
    if (slots == null || slots.length == 0) {       // Check if the parking lot has no slots
        System.out.println("Parking lot is empty.");
        return;
    }
    
// Loop through all parking slots and print each non-null slot
    for (ParkingSlot slot : slots) {
        if (slot != null) {
            System.out.println(slot);
        }
    }
}

    
    @Override
    public String toString() {
        return String.format("Lot Name: %s\nTotal Slots: %d",
            getLotName(), slots.length);
    }
}

