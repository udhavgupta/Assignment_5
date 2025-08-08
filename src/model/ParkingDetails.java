package model;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public ParkingDetails(Vehicle vehicle, String slot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = entryTime;
    }

    public void setExitDetails(LocalDateTime exitTime, double fee) {
        this.exitTime = exitTime;
        this.fee = fee;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlot() {
        return slot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getFee() {
        return fee;
    }

    public long getMinutesParked() {
        return java.time.Duration.between(entryTime, exitTime).toMinutes();
    }
}
