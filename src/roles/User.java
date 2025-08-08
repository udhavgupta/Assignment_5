package roles;

import model.ParkingDetails;
import service.ParkingLot;

import java.util.List;

public class User implements Role {
    private ParkingLot lot;
    private String vehicleNumber;

    public User(ParkingLot lot, String vehicleNumber) {
        this.lot = lot;
        this.vehicleNumber = vehicleNumber;
    }

    @Override
    public void performActions() {
        System.out.println("Parking History for: " + vehicleNumber);
        List<ParkingDetails> list = lot.getHistoryForVehicle(vehicleNumber);
        list.forEach(p -> {
            System.out.println("Slot: " + p.getSlot() + " | Entry: " + p.getEntryTime() +
                    " | Exit: " + p.getExitTime() + " | Fee: ₹" + p.getFee());
        });
    }
}
