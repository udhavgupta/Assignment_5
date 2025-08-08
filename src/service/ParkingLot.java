package service;

import exception.FullParkingLotException;
import exception.VehicleNotFoundException;
import model.ParkingDetails;
import model.Vehicle;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingLot {
    private static final int MAX_SLOTS = 10;
    private Queue<String> availableSlots = new LinkedList<>();
    private Map<String, ParkingDetails> activeParkingMap = new HashMap<>();
    private Set<Vehicle> vehicleSet = new HashSet<>();
    private List<ParkingDetails> history = new ArrayList<>();

    public ParkingLot() {
        for (int i = 1; i <= MAX_SLOTS; i++) {
            availableSlots.offer("P" + i);
        }
    }

    public synchronized String parkVehicle(Vehicle vehicle) throws FullParkingLotException {
        if (activeParkingMap.containsKey(vehicle.getVehicleNumber())) {
            return "Vehicle already parked!";
        }

        if (availableSlots.isEmpty()) {
            throw new FullParkingLotException("No slots available!");
        }

        String slot = availableSlots.poll();
        LocalDateTime now = LocalDateTime.now();
        ParkingDetails pd = new ParkingDetails(vehicle, slot, now);

        activeParkingMap.put(vehicle.getVehicleNumber(), pd);
        vehicleSet.add(vehicle);
        return slot;
    }

    public synchronized String unparkVehicle(String vehicleNumber) throws VehicleNotFoundException {
        ParkingDetails pd = activeParkingMap.get(vehicleNumber);
        if (pd == null) throw new VehicleNotFoundException("Vehicle not found!");

        LocalDateTime exitTime = LocalDateTime.now();
        long minutes = java.time.Duration.between(pd.getEntryTime(), exitTime).toMinutes();
        double fee = pd.getVehicle().calculateFee(minutes);
        pd.setExitDetails(exitTime, fee);
        history.add(pd);

        availableSlots.offer(pd.getSlot());
        activeParkingMap.remove(vehicleNumber);

        return String.format("Vehicle exited: %s | Duration: %d mins | Fee: ₹%.2f",
                vehicleNumber, minutes, fee);
    }

    public List<ParkingDetails> getActiveParkings() {
        return new ArrayList<>(activeParkingMap.values());
    }

    public List<ParkingDetails> getHistoryForVehicle(String vehicleNumber) {
        return history.stream()
                .filter(p -> p.getVehicle().getVehicleNumber().equals(vehicleNumber))
                .collect(Collectors.toList());
    }

    // Admin Reports
    public long countByType(String type) {
        return activeParkingMap.values().stream()
                .filter(p -> p.getVehicle().getType().equalsIgnoreCase(type))
                .count();
    }

    public List<ParkingDetails> getTwoWheelersMoreThanHours(long hours) {
        LocalDateTime now = LocalDateTime.now();
        return activeParkingMap.values().stream()
                .filter(p -> p.getVehicle().getType().equalsIgnoreCase("TwoWheeler"))
                .filter(p -> java.time.Duration.between(p.getEntryTime(), now).toHours() > hours)
                .collect(Collectors.toList());
    }

    public int getTotalActiveParkings() {
        return activeParkingMap.size();
    }
}
