package utils;

import java.util.regex.Pattern;

public class Validator {
    public static boolean isValidName(String name) {
        return Pattern.matches("[A-Za-z ]+", name);
    }

    public static boolean isValidVehicleNumber(String number) {
        return Pattern.matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}", number);
    }

    public static boolean isValidMobile(String mobile) {
        return Pattern.matches("[0-9]{10}", mobile);
    }
}
