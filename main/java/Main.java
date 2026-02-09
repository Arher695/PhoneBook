public class Main {

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        PhoneBook phoneBook2 = new PhoneBook();

        phoneBook.add("Ivan", "+7999467");
        phoneBook.add("Albert", "+7999467");
        phoneBook.add("Maria", "+7999468");
        phoneBook.add("Boris", "+7999468");
        phoneBook.add("Ivan", "+799946758774");

        System.out.println(phoneBook.printAllNames());

        System.out.println(phoneBook.findByName("Ivan"));

        System.out.println(phoneBook.findByNumber("+799946"));

        System.out.println(phoneBook.findByNumber("+799946758774"));

    }

}

