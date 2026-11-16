package pl.mateusz.redosz.backend.util;

import org.junit.jupiter.api.Test;
import pl.mateusz.redosz.backend.exception.InvalidPhoneNumberException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PhoneNumberUtilsTest {

    @Test
    void shouldNormalizePhoneNumber(){
        String phoneNumber = "+48123456789";

        var normalizedPhoneNumber = PhoneNumberUtils.normalize(phoneNumber);
        assertEquals("48123456789", normalizedPhoneNumber);
    }

    @Test
    void shouldRemoveWhitespaceFromPhoneNumber(){
        String phoneNumber = "+48 123 456 789";
        var normalizedPhoneNumber = PhoneNumberUtils.normalize(phoneNumber);
        assertEquals("48123456789", normalizedPhoneNumber);
    }

    @Test
    void shouldRemoveSpecialCharactersFromPhoneNumber(){
        String phoneNumber = "+48(123)456-789";
        var normalizedPhoneNumber = PhoneNumberUtils.normalize(phoneNumber);
        assertEquals("48123456789", normalizedPhoneNumber);
    }

    @Test
    void shouldReturnLastNineDigitsFromPhoneNumber(){
        String phoneNumber = "+48123456789";
        var normalizedPhoneNumber = PhoneNumberUtils.getPhoneSuffix(phoneNumber);
        assertEquals("123456789", normalizedPhoneNumber);
    }

    @Test
    void shouldThrowExceptionWhenPhoneNumberIsTooShort(){
        String phoneNumber = "+4812345";
        assertThrows(InvalidPhoneNumberException.class, () -> PhoneNumberUtils.getPhoneSuffix(phoneNumber));
    }
}
