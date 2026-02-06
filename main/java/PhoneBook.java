import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private static final PhoneBook PHONE_BOOK = new PhoneBook();
    static final Map<String, String> phoneBook = new TreeMap<>();

    private PhoneBook() {
    }

    public static PhoneBook getInstance() {
        return PHONE_BOOK;
    }

    public static int add(String name, String number) {
        if (!phoneBook.containsKey(name)) {
            phoneBook.put(name, number);
        }
        return phoneBook.size();
    }

    public static String findByNumber(String number) {
        return phoneBook.entrySet()
                .stream()
                .filter(x -> x.getValue().equals(phoneBook))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public static String findByName(String name) {
        return phoneBook.get(name);
    }

    public List<String> printAllNames() {
        return new ArrayList<>(phoneBook.keySet());
    }
}
