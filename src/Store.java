import java.util.ArrayList;

public class Store {
    private ArrayList<CISItem> cisItems;

    public Store() {
        cisItems = new ArrayList<>();
    } //TODO 4

    // TODO 5 + UML addItems
    public void addItems(CISItem cisItem) {
        cisItems.add(cisItem);
    }

    public void addBook(Book book) {
        addItems(book);
    }

    //TODO 7
    public void addPhone(Phone phone) {
        addItems(phone);
    }

    public void addMagazine(Magazine magazine) {
        addItems(magazine);
    }

    public void addArduino(Arduino arduino) {
        addItems(arduino);
    }

    // TODO 9
    public void updatePhonesLocation(String location) {
        for (CISItem item : cisItems) {
            if (item instanceof Phone) {
                item.setLocation(location);
            }
        }
    }

    // TODO 10
    public ArrayList<Phone> getAllPhones() {
        ArrayList<Phone> phones = new ArrayList<>();
        for (CISItem item : cisItems) {
            if (item instanceof Phone) {
                phones.add((Phone) item);
            }
        }
        return phones;
    }

    // TODO 12
    public ArrayList<CISItem> getItems(String itemType) {
        ArrayList<CISItem> result = new ArrayList<>();
        String t = itemType.toLowerCase();

        for (CISItem item : cisItems) {
            if (t.equals("phone") && item instanceof Phone) result.add(item);
            else if (t.equals("book") && item instanceof Book) result.add(item);
            else if (t.equals("magazine") && item instanceof Magazine) result.add(item);
            else if (t.equals("arduino") && item instanceof Arduino) result.add(item);
            else if (t.equals("readingitem") && item instanceof ReadingItem) result.add(item);
            else if (t.equals("electronicitem") && item instanceof ElectronicItem) result.add(item);
            else if (t.equals("cisitem")) result.add(item);
        }
        return result;
    }

    // TODO 14
    public void updateItems(String itemType, String property, String value) {
        String t = itemType.toLowerCase();
        String p = property.toLowerCase();

        for (CISItem item : cisItems) {
            if (!matchesType(item, t)) continue;

            // Properties on ALL CISItem
            if (p.equals("name")) item.setName(value);
            else if (p.equals("location")) item.setLocation(value);
            else if (p.equals("description")) item.setDescription(value);
            else if (p.equals("price")) item.setPrice(parseIntSafe(value));

                // Properties on ReadingItem and its subclasses
            else if (item instanceof ReadingItem) {
                ReadingItem r = (ReadingItem) item;
                if (p.equals("wordcount")) r.setWordCount(parseIntSafe(value));
                else if (p.equals("datepublished")) r.setDatePublished(value);
                else if (p.equals("author")) r.setAuthor(value);
            }

            // Book-only
            if (item instanceof Book) {
                Book b = (Book) item;
                if (p.equals("isbn")) b.setIsbn(value);
                else if (p.equals("edition")) b.setEdition(value);
                else if (p.equals("title")) b.setTitle(value);
            }

            // Magazine-only
            if (item instanceof Magazine) {
                Magazine m = (Magazine) item;
                if (p.equals("coverstorytitle")) m.setCoverStoryTitle(value);
                else if (p.equals("printdate")) m.setPrintDate(value);
            }

            // Properties on ElectronicItem and its subclasses
            else if (item instanceof ElectronicItem) {
                ElectronicItem e = (ElectronicItem) item;
                if (p.equals("storagecapacity")) e.setStorageCapacity(parseIntSafe(value));
                else if (p.equals("model")) e.setModel(value);
                else if (p.equals("make")) e.setMake(value);
                else if (p.equals("operatingsystem")) e.setOperatingSystem(value);
            }

            // Phone-only
            if (item instanceof Phone) {
                Phone ph = (Phone) item;
                if (p.equals("networktype")) ph.setNetworkType(value);
                else if (p.equals("screensize")) ph.setScreenSize(parseIntSafe(value));
            }

            // Arduino-only
            if (item instanceof Arduino) {
                Arduino a = (Arduino) item;
                if (p.equals("version")) a.setVersion(value);
            }
        }
    }

    private boolean matchesType(CISItem item, String t) {
        if (t.equals("cisitem")) return true;
        if (t.equals("phone")) return item instanceof Phone;
        if (t.equals("book")) return item instanceof Book;
        if (t.equals("magazine")) return item instanceof Magazine;
        if (t.equals("arduino")) return item instanceof Arduino;
        if (t.equals("readingitem")) return item instanceof ReadingItem;
        if (t.equals("electronicitem")) return item instanceof ElectronicItem;
        return false;
    }

    private int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    // TODO 16
    public void showAllInfo() {
        for (CISItem item : cisItems) {
            System.out.println(item);
        }
    }
}
