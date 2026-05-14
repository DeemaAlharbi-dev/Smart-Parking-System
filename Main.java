package smartparkings;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static SmartParkingSystem system = new SmartParkingSystem();
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        fillList();
        System.out.println("**** Welcome To Smart Parking System ****");
        int choice = 0;
        do {
            try {
                menu();
                choice = Integer.parseInt(input.nextLine().trim());
                switch (choice) {
                    case 1:  addVehicle(); break;
                    case 2:  removeVehicle(); break;
                    case 3:  system.displayAllVehicles();  break;
                    case 4:  system.displayByType(); break;
                    case 5:  searchVehicle(); break;
                    case 6:  showVehicleDetails(); break;
                    case 7:  makeReservation(); break;
                    case 8:  cancelReservation();  break;
                    case 9:  system.displayAllReservations();  break;
                    case 10: addSlot();  break;
                    case 11: removeSlot();    break;
                    case 12: displayAllSlots(); break;
                    case 13: findSlot();   break;
                    case 14: calculateRevenue(); break;
                    case 15: writeText(); break;
                    case 16: readText();  break;
                    case 17: openGUI();  break;
                    case 18: System.out.println("Thank you!"); break;
                    default: System.out.println("Invalid option!");
                }
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input");
                input.nextLine();
            } catch (NullPointerException ex) {
                System.err.println("Error! Object is null. Please cheack the input data");
            }  catch (ArrayIndexOutOfBoundsException ex) {
                 System.err.println("Error! Array index is out of bounds.");
            } catch (Exception ex) {
                 System.err.println("Error!"+ex.getMessage());
            }
        } while (choice != 18);
    }

    // Prints the menu.
    public static void menu() {
        System.out.print("\n 1.  Add Vehicle.\n"+" 2.  Remove Vehicle.\n"+" 3.  Display All Vehicles.\n"
     + " 4.  Display Vehicles by Type.\n" + " 5.  Search Vehicle by Owner.\n"+ " 6.  Show Vehicle Details.\n" 
     + " 7.  Make Reservation.\n" + " 8.  Cancel Reservation.\n" + " 9.  Display All Reservations.\n"
     + "10.  Add Parking Slot.\n" + "11.  Remove Parking Slot.\n" + "12.  Display All Slots.\n"
     + "13.  Find Slot by Number.\n" + "14.  Calculate Total Revenue.\n" + "15.  Save Vehicles to File.\n"
     + "16.  Read Vehicles from File.\n" + "17.  Open GUI.\n"  + "18.  Exit.\n"+"Enter YOur choice: ");
    }

    // Fills the system with sample data.
    public static void fillList() {
        Car c1 = new Car("ABC123", "Deem Alfarraj", 5.0);
        Car c2 = new Car("XYZ456", "Farah Alomran", 5.0);
        Truck t1 = new Truck("TRK789", "Jory Alotibi", 8.0);
        Motorcycle m1 = new Motorcycle("MOT321", "Deema Alharbi", 3.0);
        VIPCar v1 = new VIPCar("VIP001", "Khawlah Alkhodir", 10.0, "Ahmad");
        c1.setParkedHours(3);
        m1.setParkedHours(1);
        v1.setParkedHours(4);
        system.addVehicle(c1);
        system.addVehicle(c2);
        system.addVehicle(t1);
        system.addVehicle(m1);
        system.addVehicle(v1);

        ParkingSlot[] slots = new ParkingSlot[5];
        slots[0] = new ParkingSlot(1, null);
        slots[1] = new ParkingSlot(2, c1);
        slots[2] = new ParkingSlot(3, null);
        slots[3] = new ParkingSlot(4, t1);
        slots[4] = new ParkingSlot(5, null);
        system.getLot().setSlots(slots);

        User u1 = new User("U-01", "Deem Alfarraj", "Riyadh");
        User u2 = new User("U-02", "Farah Alomran", "Jeddah");
        Reservation r1 = new Reservation(u1, slots[1], 3);
        Reservation r2 = new Reservation(u2, slots[3], 5);
        system.addReservation(r1);
        system.addReservation(r2);
    }

    private static void addVehicle() {
        System.out.println("Select type: 1-Car  2-Truck  3-Motorcycle  4-VIP Car");
        int type = readIntInRange(">> ", 1, 4);
        String plate = readPlate("Enter plate number: ");
        String owner = readName("Enter owner name: ");
        double rate = readPositiveDouble("Enter rate per hour: ");
        switch (type) {
            case 1:  system.addVehicle(new Car(plate, owner, rate));
                     System.out.println("Car added."); break;
            case 2:  system.addVehicle(new Truck(plate, owner, rate));
                     System.out.println("Truck added."); break;
            case 3:  system.addVehicle(new Motorcycle(plate, owner, rate));
                     System.out.println("Motorcycle added."); break;
            case 4:  String valet = readName("Enter valet name: ");
                     system.addVehicle(new VIPCar(plate, owner, rate, valet));
                     System.out.println("VIP Car added."); break;
        }
    }

    private static void removeVehicle() {
        System.out.print("Enter plate number: ");
        Vehicle v = system.findVehicleByPlate(input.nextLine().trim());
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        System.out.print("Confirm removal? (Y/N): ");
        if (input.nextLine().trim().equalsIgnoreCase("Y")) {
            system.removeVehicle(v);
            System.out.println("Vehicle removed.");
        }
    }

    private static void searchVehicle() {
        System.out.print("Enter owner keyword: ");
        system.searchVehicleByOwner(input.nextLine().trim());
    }

    private static void showVehicleDetails() {
        System.out.print("Enter plate number: ");
        Vehicle v = system.findVehicleByPlate(input.nextLine().trim());
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        v.displayInfo();
        if (v instanceof VIPCar) {
            VIPCar vip = (VIPCar) v;
            System.out.println("Valet Service: " + vip.hasValetService());
        }
    }

    private static void makeReservation() {
        System.out.print("Enter user ID (e.g. U-04): ");
        String userId = input.nextLine().trim();
        String name = readName("Enter your name: ");
        String location = readLocation("Enter your location: ");
        User user = new User(userId, name, location);

        user.viewAvailableSlots(system.getLot());
        ParkingSlot slot = findSlotByNumber(readPositiveInt("Enter slot number: "));
        if (slot == null) {
            System.out.println("Slot not found.");
            return;
        }
        if (slot.getVehicle() != null) {
            System.out.println("Slot is occupied.");
            return;
        }

        System.out.print("Enter vehicle plate to park: ");
        Vehicle v = system.findVehicleByPlate(input.nextLine().trim().toUpperCase());
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        int hours = readPositiveInt("Enter reserved hours: ");
        slot.setVehicle(v);
        Reservation res = new Reservation(user, slot, hours);
        system.addReservation(res);
        res.confirmReservation();
        user.reserveSlot(slot);
    }

    private static void cancelReservation() {
        Reservation res = system.findReservationById(readPositiveInt("Enter reservation ID: "));
        if (res == null) {
            System.out.println("Reservation not found.");
            return;
        }
        res.cancelReservation();
        if (res.getSlot() != null) {
            res.getSlot().setVehicle(null);
        }
        system.removeReservation(res);
    }

    private static void calculateRevenue() {
        double rate = readPositiveDouble("Enter hourly rate (SAR): ");
        System.out.printf("Total Revenue: %.2f SAR%n", system.calculateTotalRevenue(rate));
    }

    private static void openGUI() {
        try {
            GUI.main(null);
        } catch (Exception ex) {
            System.err.println("Error "+ex.getMessage());
        }
    }

    // Array CRUD on ParkingSlot[]
    private static void addSlot() {
        int num = readPositiveInt("Enter new slot number: ");
        ParkingSlot[] old = system.getLot().getSlots();
        ParkingSlot[] arr = new ParkingSlot[old.length + 1];
        for (int i = 0; i < old.length; i++) {
            arr[i] = old[i];
        }
        arr[old.length] = new ParkingSlot(num, null);
        system.getLot().setSlots(arr);
        System.out.println("Slot " + num + " added.");
    }

    private static void removeSlot() {
        int num = readPositiveInt("Enter slot number to remove: ");
        ParkingSlot[] old = system.getLot().getSlots();
        int idx = -1;
        for (int i = 0; i < old.length; i++) {
            if (old[i].getSlotNumber() == num) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            System.out.println("Slot not found.");
            return;
        }
        ParkingSlot[] arr = new ParkingSlot[old.length - 1];
        for (int i = 0, j = 0; i < old.length; i++) {
            if (i != idx) {
                arr[j++] = old[i];
            }
        }
        system.getLot().setSlots(arr);
        System.out.println("Slot " + num + " removed.");
    }

    private static void displayAllSlots() {
        ParkingSlot[] slots = system.getLot().getSlots();
        if (slots.length == 0) {
            System.out.println("No slots available.");
            return;
        }
        for (int i = 0; i < slots.length; i++) {
            System.out.println(slots[i]);
            System.out.println("------------------------------------------");
        }
    }

    private static void findSlot() {
        int num = readPositiveInt("Enter slot number: ");
        ParkingSlot s = findSlotByNumber(num);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("Slot " + num + " not found.");
        }
    }

    private static ParkingSlot findSlotByNumber(int num) {
        ParkingSlot[] slots = system.getLot().getSlots();
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].getSlotNumber() == num) {
                return slots[i];
            }
        }
        return null;
    }

    // Validation helpers
    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            boolean valid = raw.length() > 0;
            for (int i = 0; i < raw.length() && valid; i++) {
                if (!Character.isDigit(raw.charAt(i))) {
                    valid = false;
                }
            }
            if (valid) {
                int v = Integer.parseInt(raw);
                if (v > 0) {
                    return v;
                }
            }
            System.out.println("Please enter a positive integer.");
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            boolean valid = raw.length() > 0;
            for (int i = 0; i < raw.length() && valid; i++) {
                if (!Character.isDigit(raw.charAt(i))) {
                    valid = false;
                }
            }
            if (valid) {
                int v = Integer.parseInt(raw);
                if (v >= min && v <= max) {
                    return v;
                }
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            boolean valid = raw.length() > 0;
            int dots = 0;
            for (int i = 0; i < raw.length() && valid; i++) {
                char c = raw.charAt(i);
                if (c == '.') {
                    if (++dots > 1) {
                        valid = false;
                    }
                } else if (!Character.isDigit(c)) {
                    valid = false;
                }
            }
            if (valid) {
                double v = Double.parseDouble(raw);
                if (v > 0) {
                    return v;
                }
            }
            System.out.println("Please enter a positive number.");
        }
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            if (raw.length() >= 2 && raw.length() <= 25) {
                boolean valid = true;
                for (int i = 0; i < raw.length() && valid; i++) {
                    char c = raw.charAt(i);
                    if (!Character.isLetter(c) && c != ' ') {
                        valid = false;
                    }
                }
                if (valid) {
                    return raw;
                }
            }
            System.out.println("Name must be 2-25 English letters and spaces.");
        }
    }

    private static String readPlate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim().toUpperCase();
            if (raw.length() >= 6 && raw.length() <= 8) {
                boolean valid = true;
                for (int i = 0; i < raw.length() && valid; i++) {
                    if (!Character.isLetterOrDigit(raw.charAt(i))) {
                        valid = false;
                    }
                }
                if (valid) {
                    return raw;
                }
            }
            System.out.println("Plate must be 6-8 uppercase letters and digits.");
        }
    }

    private static String readLocation(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            if (raw.length() >= 2 && raw.length() <= 25) {
                boolean valid = true;
                for (int i = 0; i < raw.length() && valid; i++) {
                    char c = raw.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != ' ') {
                        valid = false;
                    }
                }
                if (valid) {
                    return raw;
                }
            }
            System.out.println("Location must be 2-28 letters, digits, and spaces.");
        }
    }

    /*
      Saves all vehicles to the vehicles text file.
     */
    public static void writeText() {
        try {
            Formatter output = new Formatter("vehicles.txt");
            if (system.getVehicles().isEmpty()) {
                System.out.println("No vehicles yet.");
            } else {
                for (Vehicle ele : system.getVehicles()) {
                    output.format(ele.toString() + "\n");
                    output.format("\n---------------------------------------------\n");
                }
                System.out.println("All vehicles saved to the text file vehicles.txt");
            }
            output.close();
        }  catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
  
        }catch (Exception ex) {
            System.err.println("Error."+ex.getMessage());
 
        }
    }

    /*
      Reads the text file line by line and prints each line.
     */
    public static void readText() {
        try {
            Scanner fileIn = new Scanner(new File("vehicles.txt"));
            while (fileIn.hasNextLine()) {
                System.out.println(fileIn.nextLine());
            }
            fileIn.close();
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
        } catch (Exception ex) {
             System.err.println("Error."+ex.getMessage());
        }
    }
    
    
   
    
    
}

