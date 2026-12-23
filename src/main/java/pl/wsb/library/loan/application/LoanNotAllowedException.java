package pl.wsb.library.loan.application;

/** Reguła biznesowa: wypożyczenie niedozwolone, np. książka niedostępna albo czytelnik nieaktywny (w API: 409). */
public class LoanNotAllowedException extends RuntimeException {

    public LoanNotAllowedException(String message) {
        super(message);
    }
}
