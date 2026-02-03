import org.junit.Test;

import static org.junit.Assert.*;

public class PhoneBookTest {

    @Test
    public void testAdd() {
        PhoneBook phoneBook = new PhoneBook();
        int result = phoneBook.add("Ivan", "+7999467");
        assertEquals(0, result);
    }
    @Test
    public void testFindByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        String result = phoneBook.findByNumber("+7999467");
        assertNull(result);
    }
    @Test
    public void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        String result = phoneBook.findByName("Ivan");
        assertNull(result);
    }
    @Test
    public void testPrintAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.printAllNames();

    }
}
