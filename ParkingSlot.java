package smartparkings;


public class ParkingSlot {

    private int slotNumber;
    private Vehicle vehicle;


    public ParkingSlot() {
        this(0, null);
    }

    public ParkingSlot(int slotNumber, Vehicle vehicle) {
        setSlotNumber(slotNumber);
        this.vehicle = vehicle;
    }

    public int getSlotNumber() { return slotNumber; }

    public void setSlotNumber(int slotNumber) {
        if (slotNumber < 0) throw new IllegalArgumentException("Slot number cannot be negative");
        this.slotNumber = slotNumber;
    }

    public Vehicle getVehicle() { return vehicle; }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

   @Override
    public String toString() {
        String vehicleInfo = (vehicle == null) ? "Empty" : vehicle.getPlateNumber();
        return String.format("Slot Number: %d\nVehicle: %s",
            slotNumber, vehicleInfo);
    }

    public void displayInfo() {
        if (vehicle == null) {
            System.out.println("Slot Number: " + slotNumber + "\nVehicle: Empty");
        } else {
            System.out.println("Vehicle info:\n" + vehicle.toString() + "\nSlot Number: " + slotNumber);
        }
    }
}
