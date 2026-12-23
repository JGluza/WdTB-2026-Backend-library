package pl.wsb.library.catalog.application;

/** Nie ma książki o podanym numerze ISBN (w API: 404). */
public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String isbn) {
        super("Nie ma książki o numerze ISBN " + isbn);
    }
}
