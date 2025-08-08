import exception.InvalidMobileNumberException;
import exception.InvalidVehicleNumberException;
import model.ElectricVehicle;
import model.FourWheeler;
import model.TwoWheeler;
import model.Vehicle;
import roles.Admin;
import roles.Role;
import roles.User;
import service.ParkingLot;
import utils.Validator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Park Vehicle\n2. Unpark Vehicle\n3. Admin View\n4. View My Parking History\n5. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Owner Name: ");
                        String name = sc.nextLine();
                        if (!Validator.isValidName(name)) throw new InvalidVehicleNumberException("Invalid name!");

                        System.out.print("Enter Vehicle Number (XX00XX0000): ");
                        String vno = sc.nextLine();
                        if (!Validator.isValidVehicleNumber(vno)) throw new InvalidVehicleNumberException("Invalid vehicle number!");

                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.nextLine();
                        if (!Validator.isValidMobile(mobile)) throw new InvalidMobileNumberException("Invalid mobile number!");

                        System.out.print("Enter Vehicle Type (1-TwoWheeler, 2-FourWheeler, 3-Electric): ");
                        int type = sc.nextInt();
                        Vehicle v;
                        switch (type) {
                            case 1: v = new TwoWheeler(name, vno, mobile); break;
                            case 2: v = new FourWheeler(name, vno, mobile); break;
                            case 3: v = new ElectricVehicle(name, vno, mobile); break;
                            default: throw new IllegalArgumentException("Invalid type!");
                        }
                        String slot = lot.parkVehicle(v);
                        System.out.println("Vehicle added: " + vno + " | Slot: " + slot + " | Entry Time: " + java.time.LocalDateTime.now());
                        break;

                    case 2:
                        System.out.print("Enter Vehicle Number: ");
                        String vnum = sc.nextLine();
                        System.out.println(lot.unparkVehicle(vnum));
                        break;

                    case 3:
                        Role admin = new Admin(lot);
                        admin.performActions();
                        break;

                    case 4:
                        System.out.print("Enter your vehicle number: ");
                        String yourVno = sc.nextLine();
                        Role user = new User(lot, yourVno);
                        user.performActions();
                        break;

                    case 5:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
