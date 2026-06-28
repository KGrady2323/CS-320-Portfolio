package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testContactCreation() {

        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "123 Main Street"
        );

        assertEquals("John", contact.getFirstName());
    }

    @Test
    public void testInvalidContactId() {

        assertThrows(IllegalArgumentException.class, () -> {

            new Contact(
                    "12345678901",
                    "John",
                    "Smith",
                    "1234567890",
                    "123 Main Street"
            );
        });
    }
}