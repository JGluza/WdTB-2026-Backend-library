package pl.wsb.library.reader.application;

/** Nie ma czytelnika o podanym id albo e-mailu (w API: 404). */
public class ReaderNotFoundException extends RuntimeException {

    public ReaderNotFoundException(Long id) {
        super("Nie ma czytelnika o id " + id);
    }

    public ReaderNotFoundException(String email) {
        super("Nie ma czytelnika o e-mailu " + email);
    }
}
