package model;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutes) {
        return Math.ceil(minutes / 60.0) * 20;
    }

    @Override
    public String getType() {
        return "FourWheeler";
    }
}
