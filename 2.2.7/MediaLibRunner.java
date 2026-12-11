//Sophia Liao
//12-10-2026
//APCSA

/**
 * Activity 2.2.7
 *
 * The runner for the MediaLib program
 */
public class MediaLibRunner {
    public static void main(String[] args) {
        System.out.println("Welcome to your Media Library");
        MediaLib myLib = new MediaLib();

        // Changing State
        Book myBook = new Book("The Hobbit", "Tolkien");
        System.out.println("Book created " + myBook);
        myLib.addBook(myBook);
        System.out.println("My Library: " + myLib);

        // Primitive Parameters
        int myRating = 5;
        myBook.adjustRating(myRating);
        System.out.println(myBook);

        myRating = 8;
        System.out.println(myBook);

        myBook.adjustRating(10);
        System.out.println("After adding 10: " + myBook);

        myBook.adjustRating(-10);
        System.out.println("After subtracting 10: " + myBook);

        myBook.adjustRating(-2);
        System.out.println("After subtracting 2: " + myBook);

        // Object Parameters
        myBook.setTitle("The Hobbit: Revised Edition");
        System.out.println(myBook);
        System.out.println(myLib);

        myBook.setAuthor("J.R.R. Tolkien");
        System.out.println(myBook);
        System.out.println(myLib);

        /* A primitive parameter receives a copy of the
         * primitive value. An object parameter receives
         * a copy of the reference value. Both references
         * can point to the same object, so changes to
         * that object can be seen through either reference.
         */

        Book anotherBook = myLib.getBook();
        anotherBook.setTitle("The Hobbit: Final Edition");
        System.out.println(anotherBook);
        System.out.println(myLib);

        // Object References
        System.out.println("You have a NEW Library");
        MediaLib myLib2 = new MediaLib();

        Book newBook = new Book("To Kill a Mockingbird", "Lee");
        myLib2.addBook(newBook);
        System.out.println(myLib2);

        newBook = new Book("1984", "Orwell");
        System.out.println(myLib2);

        // Reassigning newBook changes its reference,
        // not the original Book. myLib2 still refers
        // to the original book, so its output stays the same.

        // Testing
        Book book1 = new Book("1984", "Orwell");
        Book book2 = new Book("1984", "Orwell");
        Book book3 = new Book("Animal Farm", "Orwell");
        Book book4 = new Book("1984", "Different Author");

        System.out.println(book1.equals(book2));
        System.out.println(book1.equals(book3));
        System.out.println(book1.equals(book4));
        System.out.println(book1.equals(book1));
    }
}