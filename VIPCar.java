package smartparkings;

import static smartparkings.Payable.LATE_FEE_PER_HOUR;


public class VIPCar extends Car {

    private String valetName;

    public VIPCar() {
        this("", "", 0.0, "");
    }

    public VIPCar(String plateNumber, String ownerName, double ratePerHourCar, String valetName) {
        super(plateNumber, ownerName, ratePerHourCar);
        setValetName(valetName);
    }

    public String getValetName() { return valetName; }

    public void setValetName(String valetName) {
        this.valetName = valetName;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() * 1.5;
    }

    public boolean hasValetService() {
        return true;
    }

    @Override
public double payFee() {
 
    double basePrice = calculatePrice();
    if (getParkedHours() > 3) {
        double extraHours = getParkedHours() - 3;
        double lateFee = extraHours * LATE_FEE_PER_HOUR; 
        return basePrice + lateFee+5;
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
        return String.format("%s\nValet Name: %s",
            super.toString(), getValetName());
    }
}

