package model;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutes) {
        return Math.ceil(minutes / 60.0) * 10;
    }

    @Override
    public String getType() {
        return "TwoWheeler";
    }
}
