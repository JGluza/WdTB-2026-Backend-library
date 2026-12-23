package pl.wsb.library.loan.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// dane od klienta: którą książkę (ISBN), komu (e-mail czytelnika) i na ile dni
public class NewLoanByIsbnRequestDTO {

    @NotBlank
    private String isbn;

    @NotBlank
    @Email
    private String readerEmail;

    // najwyżej 60 dni: dłuższe wypożyczenie to już przedłużenie
    @Min(1)
    @Max(60)
    private int days;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getReaderEmail() {
        return readerEmail;
    }

    public void setReaderEmail(String readerEmail) {
        this.readerEmail = readerEmail;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }
}
