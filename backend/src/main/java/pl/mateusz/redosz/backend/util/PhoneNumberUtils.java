package pl.mateusz.redosz.backend.util;

import pl.mateusz.redosz.backend.exception.InvalidPhoneNumberException;

public class PhoneNumberUtils {
    private PhoneNumberUtils() {}

    public static String normalize(String phoneNumber) {
        return phoneNumber.replaceAll("\\D", "");
    }

    public static String getPhoneSuffix(String phoneNumber) {
        var normalized = normalize(phoneNumber);

        if (normalized.length() < 9) {
            throw new InvalidPhoneNumberException("Invalid phone number");
        }

        return normalized.substring(normalized.length() - 9);
    }
}
