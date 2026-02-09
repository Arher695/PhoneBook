import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {

    final Map<String, String> phoneBookName = new TreeMap<>();
    final Map<String, String> phoneBookNumber = new HashMap<>();

    public int add(String name, String number) {
        String previewPhone = phoneBookName.get(name);
        if(previewPhone != null && !previewPhone.equals(number)) {
            phoneBookName.remove(previewPhone);
        }
        phoneBookName.put(name, number);
        phoneBookNumber.put(number, name);

        return phoneBookName.size();
    }

    public String findByNumber(String number) {
        return phoneBookNumber.get(number);
    }

    public String findByName(String name) {
        return phoneBookName.get(name);
    }

    public Map<String, String> printAllNames() {
        return phoneBookName;
    }
}
