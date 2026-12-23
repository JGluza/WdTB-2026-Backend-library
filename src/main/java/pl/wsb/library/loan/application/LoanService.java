package pl.wsb.library.loan.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.library.catalog.application.BookNotFoundException;
import pl.wsb.library.catalog.entity.Book;
import pl.wsb.library.catalog.repository.BookRepository;
import pl.wsb.library.loan.dto.BookLoanCountDTO;
import pl.wsb.library.loan.dto.LoanResponseDTO;
import pl.wsb.library.loan.dto.NewLoanByIsbnRequestDTO;
import pl.wsb.library.loan.entity.Loan;
import pl.wsb.library.loan.entity.LoanStatus;
import pl.wsb.library.loan.repository.LoanRepository;
import pl.wsb.library.reader.application.ReaderNotFoundException;
import pl.wsb.library.reader.entity.Reader;
import pl.wsb.library.reader.repository.ReaderRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class LoanService {

    private final LoanRepository loans;
    private final BookRepository books;
    private final ReaderRepository readers;

    public LoanService(LoanRepository loans, BookRepository books, ReaderRepository readers) {
        this.loans = loans;
        this.books = books;
        this.readers = readers;
    }

    // raport P3: ile razy wypożyczono każdą książkę
    public List<BookLoanCountDTO> booksReport() {
        return loans.loansPerBook().stream().map(BookLoanCountDTO::from).toList();
    }

    // wypożyczenie po ISBN książki i e-mailu czytelnika; od dziś na podaną liczbę dni
    @Transactional
    public LoanResponseDTO borrowByIsbn(NewLoanByIsbnRequestDTO request) {
        Book book = books.findByIsbn(request.getIsbn())
                .orElseThrow(() -> new BookNotFoundException(request.getIsbn()));
        Reader reader = readers.findByEmail(request.getReaderEmail())
                .orElseThrow(() -> new ReaderNotFoundException(request.getReaderEmail()));
        // reguły biznesowe: nie wypożyczamy niedostępnej książki ani nieaktywnemu czytelnikowi
        if (!book.getAvailable()) {
            throw new LoanNotAllowedException("Książka „" + book.getTitle() + "” jest niedostępna");
        }
        if (!reader.getActive()) {
            throw new LoanNotAllowedException("Czytelnik " + reader.getFullName() + " jest nieaktywny");
        }
        // zmiana w encji zarządzanej zapisze się sama przy końcu transakcji
        book.markBorrowed();
        LocalDate today = LocalDate.now();
        Loan saved = loans.save(new Loan(book, reader, today, today.plusDays(request.getDays()), null, LoanStatus.ACTIVE, null));
        return LoanResponseDTO.from(saved);
    }
}
