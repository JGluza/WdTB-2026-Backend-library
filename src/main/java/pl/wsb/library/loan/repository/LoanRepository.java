package pl.wsb.library.loan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.library.loan.entity.Loan;

import java.util.List;

public interface  LoanRepository extends JpaRepository<Loan, Long> {

    // wypożyczenia czytelnika o podanym imieniu i nazwisku (zapytanie przez relację Loan.reader)
    List<Loan> findByReader_FullName(String fullName);

    // wypożyczenia książki o podanym numerze ISBN (zapytanie przez relację Loan.book)
    List<Loan> findByBook_Isbn(String isbn);

    // P1: wypożyczenia czytelników mieszkających w podanym mieście, od najbliższego terminu zwrotu
    List<Loan> findByReader_Address_CityOrderByDueDateAsc(String city);
}
