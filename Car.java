package smartparkings;

/**
 * Represents a Car in the smart parking system
 * @author Deema
 */
public class Car extends Vehicle {

    private double ratePerHourCar;

    public Car() {
        this("", "", 0.0);
    }

 
    public Car(String plateNumber, String ownerName, double ratePerHourCar) throws IllegalArgumentException {
        super(plateNumber, ownerName);
        setRatePerHourCar(ratePerHourCar);
    }
   
    //Sets the hourly rate and checks that it is not negative
        public void setRatePerHourCar(double ratePerHourCar) {
        if (ratePerHourCar < 0) throw new IllegalArgumentException("Rate cannot be negative");
        this.ratePerHourCar = ratePerHourCar;
    }

  public double getRatePerHourCar() { return ratePerHourCar; }
  
//Calculates the basic parking price
    @Override
    public double calculatePrice() {
        return ratePerHourCar * getParkedHours();
    }

 // Calculates the final price after adding the late fee if the parking hours are more than 3   
   @Override
public double payFee() {
 
    double basePrice = calculatePrice();
    if (getParkedHours() > 3) {
        double extraHours = getParkedHours() - 3;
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
        return String.format("%s\nRate Per Hour (Car): %.2f",
            super.toString(), getRatePerHourCar());
    }
}

