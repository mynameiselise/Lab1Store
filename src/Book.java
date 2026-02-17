public class Book extends ReadingItem {
    private String isbn;
    private String edition;
    private String title;

    public Book(String name, String location, int price, String description,
                int wordCount, String datePublished, String author,
                String isbn, String edition, String title) {
        super(name, location, price, description, wordCount, datePublished, author);
        this.isbn = isbn;
        this.edition = edition;
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getEdition() {
        return edition;
    }

    public String getTitle() {
        return title;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", edition='" + edition + '\'' +
                ", title='" + title + '\'' +
                ", base=" + super.toString() +
                '}';
    }
}
