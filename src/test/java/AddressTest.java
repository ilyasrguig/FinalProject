import org.example.Address;
import org.example.Province;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddressTest {
    @Test
    void PostalCodeValid_checksLengthAndAlternatingLettersAndDigits() {
        assertEquals(true, Address.isPostalCodeValid("a1B2c3"));
        assertEquals(false, Address.isPostalCodeValid(null));
        assertEquals(false, Address.isPostalCodeValid("A1B2C"));
        assertEquals(false, Address.isPostalCodeValid("A1B 2C3"));
        assertEquals(false, Address.isPostalCodeValid("11B2C3"));
        assertEquals(false, Address.isPostalCodeValid("A1B2CC"));
    }

    @Test
    void savesOnlyValidUppercaseCodes() {
        Address address = new Address(5, "Main", "Toronto", Province.ON, "a1b2c3");

        assertEquals("A1B2C3", address.getPostalCode());

        address.setPostalCode("m5v1a1");
        assertEquals("M5V1A1", address.getPostalCode());

        address.setPostalCode("wrong");
        assertEquals("M5V1A1", address.getPostalCode());
    }

    @Test
    void invalidCodeLeavesFieldsEmpty() {
        Address address = new Address(5, "Main", "Toronto", Province.ON, "bad");
        assertEquals(0, address.getStreetNo());
        assertEquals(null, address.getCity());
        assertEquals(null, address.getStreet());
        assertEquals(null, address.getProvince());
        assertEquals(null, address.getPostalCode());
    }
}
