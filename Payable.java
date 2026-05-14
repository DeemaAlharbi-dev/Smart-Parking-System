package smartparkings;

// Contract for any class that processes a parking fee.
public interface Payable {

    public static final double LATE_FEE_PER_HOUR = 2.0;

    public abstract double payFee();
}

