//Sophia Liao
//12-10-2026
//APCSA

/**
 * Activity 2.2.7
 *
 * A MediaLib class for the MediaLibrary program
 */
public class MediaLib {
    private Book book;

    public void addBook(Book b) {
        book = b;
    }

    public Book getBook() {
        return book;
    }

    public String toString() {
        String info = "Media Library:\n" + book;
        return info;
    }
}