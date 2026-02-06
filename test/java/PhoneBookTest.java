import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class PhoneBookTest {
    PhoneBook phoneBook = PhoneBook.getInstance();

    @Test
    public void testAdd() {
        int result = phoneBook.add("Ivan", "+7999467");
        assertEquals(1, result);
    }

    @Test
    public void testFindByNumber() {
        String result = phoneBook.findByNumber("+7999467");
        assertNull(result);
    }

    @Test
    public void testFindByName() {
        String result = phoneBook.findByName("Ivan");
        assertNull("Ivan", result);
    }

    @Test
    public void testPrintAllNames() {
        phoneBook.add("Ivan", "+7999467");
        phoneBook.add("Maria", "+7999464");
        List<String> expected = new ArrayList<>(Arrays.asList("Ivan", "Maria"));
        List<String> result = phoneBook.printAllNames();
        Assertions.assertEquals(expected, result);

    }
}
