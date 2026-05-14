
package smartparkings;

import static smartparkings.Payable.LATE_FEE_PER_HOUR;

public class Truck extends Vehicle {

    private double ratePerHourTruck;

    public Truck() {
        this("", "", 0.0);
    }

    public Truck(String plateNumber, String ownerName, double ratePerHourTruck) throws IllegalArgumentException{
        super(plateNumber, ownerName);
        setRatePerHourTruck(ratePerHourTruck);
    }

    public double getRatePerHourTruck() { return ratePerHourTruck; }

    // sets the truck parking rate per hour and prevent negative value 
    public void setRatePerHourTruck(double ratePerHourTruck) {
        if (ratePerHourTruck < 0) throw new IllegalArgumentException("Rate cannot be negative");
        this.ratePerHourTruck = ratePerHourTruck;
    }

    @Override
    public double calculatePrice() {
        return ratePerHourTruck * getParkedHours();
    }

  // calculate the total parking fee and adds a late fee if parking exceeds 2 hours.  
      @Override
public double payFee() {
    double basePrice = calculatePrice();
    if (getParkedHours() > 2) {
        double extraHours = getParkedHours() - 2;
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
        return String.format("%s\nRate Per Hour (Truck): %.2f",
            super.toString(), getRatePerHourTruck());
    }
}
