package smartparkings;

public class Motorcycle extends Vehicle {

    private double ratePerHourMotorcycle;
    
    public Motorcycle() {
        this("", "", 0.0);
    }

    public Motorcycle(String plateNumber, String ownerName, double ratePerHourMotorcycle) throws IllegalArgumentException{
        super(plateNumber, ownerName);
        setRatePerHourMotorcycle(ratePerHourMotorcycle);
    }
    
     // Sets the hourly rate and checks that it is not negative
    public void setRatePerHourMotorcycle(double ratePerHourMotorcycle) {
        if (ratePerHourMotorcycle < 0) throw new IllegalArgumentException("Rate cannot be negative");
        this.ratePerHourMotorcycle = ratePerHourMotorcycle;
    }
    
     public double getRatePerHourMotorcycle() { return ratePerHourMotorcycle; }

    // Calculates the basic parking price+
    @Override
    public double calculatePrice() {
        return ratePerHourMotorcycle * getParkedHours();
    }
    
    // Calculates the final price after adding the late fee if the parking hours are more than 5
     @Override
public double payFee() {
    double basePrice = calculatePrice();
    if (getParkedHours() > 5) {
        double extraHours = getParkedHours() - 5;
        double lateFee = extraHours * LATE_FEE_PER_HOUR; 
        return basePrice + lateFee;
    } else{
    return basePrice;
    }
}

 @Override
    public void displayInfo() {
        System.out.println(toString()+" Price after adding fee(*note:if there is no fee original price will be displayed):"+payFee());
    }

    @Override
    public String toString() {
        return String.format("%s\nRate Per Hour (Motorcycle): %.2f",
            super.toString(), getRatePerHourMotorcycle());
    }
}

