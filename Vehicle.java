

package smartparkings;


public abstract class Vehicle implements Payable {

    private String plateNumber;
    private final String OWNER_NAME;
    private int parkHour;
    protected static int vehicleCount;

    
    public Vehicle() {
        this("", "");
    }

        public Vehicle(String plateNumber, String ownerName) {
        this.OWNER_NAME = ownerName;
        setPlateNumber(plateNumber);
        setParkedHours(0);
        vehicleCount++;
    }

    public String getPlateNumber() { return plateNumber; }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber.trim().toUpperCase();
    }

    public String getOwnerName() { return OWNER_NAME; }

    public int getParkedHours() { return parkHour; }
    
 // sets the number of parked hourse and prevents negative values.
    public void setParkedHours(int hours) {
        if (hours < 0) throw new IllegalArgumentException("Park hours cannot be negative");
        this.parkHour = hours;
    }

    protected static int getNumberOfVehicles() { return vehicleCount; }
    
     @Override
    public String toString() {
        return String.format("Plate Number: %s\nOwner Name: %s\nParked Hours: %d\nNumber Of Vehicles: %d",
            plateNumber, OWNER_NAME, parkHour,vehicleCount);
    }
    
  
// Methods that must be overridn to provide the implementatin in each class
    public abstract double calculatePrice();

    public abstract void displayInfo();

   
    
}
