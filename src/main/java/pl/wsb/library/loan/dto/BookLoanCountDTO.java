package pl.wsb.library.loan.dto;

import pl.wsb.library.loan.repository.BookLoanCount;

// wiersz raportu P3: tytuł książki i liczba jej wypożyczeń
public class BookLoanCountDTO {

    private final String title;
    private final long loans;

    public BookLoanCountDTO(String title, long loans) {
        this.title = title;
        this.loans = loans;
    }

    // projekcja z repozytorium → DTO; projekcja nie wychodzi poza serwis
    public static BookLoanCountDTO from(BookLoanCount row) {
        return new BookLoanCountDTO(row.getTitle(), row.getLoans());
    }

    public String getTitle() {
        return title;
    }

    public long getLoans() {
        return loans;
    }
}
