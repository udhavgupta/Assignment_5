package roles;

import model.ParkingDetails;
import service.ParkingLot;

import java.time.format.DateTimeFormatter;

public class Admin implements Role {
    private ParkingLot lot;

    public Admin(ParkingLot lot) {
        this.lot = lot;
    }

    @Override
    public void performActions() {
        System.out.println("Vehicles currently parked:");
        int i = 1;
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern(" hh : mm a");

        for (ParkingDetails pd : lot.getActiveParkings()) {
            String time = pd.getEntryTime().format(timeFormatter);
            System.out.println(i++ + ". " + pd.getVehicle().getVehicleNumber()
                    + " (" + pd.getVehicle().getType() + ") - Since: " + time);
        }

        System.out.println("\n[Admin Report]");
        System.out.println("- Total Vehicles Parked: " + lot.getTotalActiveParkings());
        System.out.println("- Electric Vehicles: " + lot.countByType("Electric"));
        System.out.println("- 2-Wheelers > 3 hours: " + lot.getTwoWheelersMoreThanHours(3).size());
    }
}
