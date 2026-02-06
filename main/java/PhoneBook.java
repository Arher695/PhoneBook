import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class PhoneBook {

    static HashMap<String, String> phoneBook = new HashMap<>();


    public static int add(String name, String number) {
        phoneBook.put(name, number);
        return phoneBook.size();

    }

    public static String findByNumber(String number) {
        Optional<String> result = phoneBook.entrySet().stream()
                .filter(n -> n.getValue().equals(number))
                .map(Map.Entry::getKey)
                .findFirst();
        return result.orElse("");
    }

    public static String findByName(String name) {
        return phoneBook.get(name);
    }

    public void printAllNames() {
        Map<String, String> sortedMap = new TreeMap<>(phoneBook);
        sortedMap.keySet().forEach(System.out::println);

    }

}
