package model;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutes) {
        return Math.ceil(minutes / 60.0) * 15;
    }

    @Override
    public String getType() {
        return "Electric";
    }
}
