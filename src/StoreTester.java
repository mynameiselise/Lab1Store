import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class StoreTester {
    //TODO 6
    @Test
    public void addBookTest() {
        Store store = new Store();

        Book book = new Book(
                "BookItemName", "Shelf A", 120, "A CS book",
                50000, "2022-01-01", "Some Author",
                "978-123", "1st", "Intro to OOP"
        );

        store.addBook(book);

        // The instructions say: program should not crash, assertTrue(true) is acceptable
        assertTrue(true);
    }

    //TODO 8
    @Test
    public void addBookAndPhoneTest() {
        Store store = new Store();

        Book book = new Book(
                "BookItemName", "Shelf A", 120, "A CS book",
                50000, "2022-01-01", "Some Author",
                "978-123", "1st", "Intro to OOP"
        );

        Phone phone = new Phone(
                "PhoneItemName", "Drawer 1", 5000, "School phone",
                128, "iPhone 14", "Apple", "iOS",
                "5G", 6
        );

        store.addBook(book);
        store.addPhone(phone);

        assertTrue(true);
    }

    //TODO 11
    @Test
    public void updatePhonesLocationAndGetAllPhonesTest() {
        Store store = new Store();

        Phone p1 = new Phone("P1", "Old Room", 1000, "Phone 1",
                64, "Model1", "Make1", "OS1", "4G", 6);
        Phone p2 = new Phone("P2", "Old Room", 2000, "Phone 2",
                128, "Model2", "Make2", "OS2", "5G", 7);

        store.addPhone(p1);
        store.addPhone(p2);

        store.updatePhonesLocation("Room 512");

        ArrayList<Phone> phones = store.getAllPhones();

        for (Phone ph : phones) {
            assertEquals("Room 512", ph.getLocation());
        }
    }

    //TODO 13
    @Test
    public void getItemsTest() {
        Store store = new Store();

        store.addPhone(new Phone("P1", "L1", 1000, "Phone",
                64, "M1", "Mk1", "OS1", "4G", 6));

        store.addBook(new Book("B1", "Shelf", 100, "Book",
                1000, "2020", "Author", "ISBN", "1st", "Title"));

        store.addMagazine(new Magazine("Mag1", "Rack", 50, "Magazine",
                2000, "2021", "Editor", "Cover Story", "2021-10"));

        assertEquals(1, store.getItems("phone").size());
        assertEquals(1, store.getItems("book").size());
        assertEquals(1, store.getItems("magazine").size());
        assertEquals(3, store.getItems("cisitem").size());
    }

    //TODO 15
    @Test
    public void updateItemsTest() {
        Store store = new Store();

        Phone p1 = new Phone("P1", "Old", 1000, "Phone",
                64, "M1", "Mk1", "OS1", "4G", 6);
        Phone p2 = new Phone("P2", "Old", 2000, "Phone",
                128, "M2", "Mk2", "OS2", "5G", 7);

        Book b1 = new Book("B1", "Shelf", 100, "Book",
                1000, "2020", "Author", "ISBN", "1st", "Title");

        Magazine m1 = new Magazine("Mag1", "Rack", 50, "Magazine", 5000,
                "April2025","Elise","Nihao","April2025");

        store.addPhone(p1);
        store.addPhone(p2);
        store.addBook(b1);
        store.addMagazine(m1);

        // Example from instructions: updateItem("phone", "location", "Room 511")
        store.updateItems("phone", "location", "Room 511");

        for (Phone ph : store.getAllPhones()) {
            assertEquals("Room 511", ph.getLocation());
        }

        // Another combination: update all books' price
        store.updateItems("book", "price", "999");
        ArrayList<CISItem> books = store.getItems("book");
        assertEquals(999, books.get(0).getPrice());

        // Another combination: update all magazines' coverStoryTitle
        store.updateItems("magazine", "coverStoryTitle", "Bonjour");
        ArrayList<CISItem> magazines = store.getItems("magazine");
        Magazine m = (Magazine) magazines.get(0);
        assertEquals("Bonjour", m.getCoverStoryTitle());
    }
}
