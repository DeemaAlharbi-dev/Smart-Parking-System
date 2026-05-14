package smartparkings;

import java.util.ArrayList;


public class SmartParkingSystem {
private ArrayList<Vehicle> vehicles;
    private ArrayList<Reservation> reservations;
    private ParkingLot lot;

    public SmartParkingSystem() {
        vehicles     = new ArrayList<>();
        reservations = new ArrayList<>();
        lot          = new ParkingLot("Main Lot", new ParkingSlot[0]);
    }

    public void addVehicle(Vehicle v) { vehicles.add(v); }
    public void removeVehicle(Vehicle v) { vehicles.remove(v); }

    public Vehicle findVehicleByPlate(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plate)) return v;
        }
        return null;
    }

    public void displayAllVehicles() {
        for (Vehicle v : vehicles) {
            System.out.println(v);
            System.out.println("------------------------------------------");
        }
    }

    public void displayByType() {
        System.out.println("--- Cars ---");
        for (Vehicle v : vehicles) {
            if (v instanceof Car && !(v instanceof VIPCar)) {
                System.out.println(v);
                System.out.println("------------------------------------------");
            }
        }
        System.out.println("--- VIP Cars ---");
        for (Vehicle v : vehicles) {
            if (v instanceof VIPCar) {
                System.out.println(v);
                System.out.println("------------------------------------------");
            }
        }
        System.out.println("--- Trucks ---");
        for (Vehicle v : vehicles) {
            if (v instanceof Truck) {
                System.out.println(v);
                System.out.println("------------------------------------------");
            }
        }
        System.out.println("--- Motorcycles ---");
        for (Vehicle v : vehicles) {
            if (v instanceof Motorcycle) {
                System.out.println(v);
                System.out.println("------------------------------------------");
            }
        }
    }

    public void searchVehicleByOwner(String keyword) {
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getOwnerName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(v);
                System.out.println("------------------------------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No vehicles found for: " + keyword);
    }


    public void addReservation(Reservation r) { reservations.add(r); }
    public void removeReservation(Reservation r) { reservations.remove(r); }

    public Reservation findReservationById(int id) {
        for (Reservation r : reservations) {
            if (r.getReservationId() == id) return r;
        }
        return null;
    }

    public void displayAllReservations() {
        for (Reservation r : reservations) {
            System.out.println(r);
            System.out.println("==========================================");
        }
    }

    public double calculateTotalRevenue(double rate) {
        double total = 0;
        for (Reservation r : reservations) {
            if (r.isActive()) {
                total += r.getReservedHours() * rate;
            }
        }
        return total;
    }

    public ParkingLot getLot() { return lot; }
    public void setLot(ParkingLot lot) { this.lot = lot; }

    public ArrayList<Vehicle> getVehicles() { return vehicles; }
    public ArrayList<Reservation> getReservations() { return reservations; }
}