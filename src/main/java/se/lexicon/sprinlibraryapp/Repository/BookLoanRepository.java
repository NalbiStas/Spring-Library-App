package se.lexicon.sprinlibraryapp.Repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import se.lexicon.sprinlibraryapp.entity.BookLoan;

import java.time.LocalDate;
import java.util.List;

public interface BookLoanRepository extends JpaRepository<BookLoan, Integer> {

    List<BookLoan> findByBorrower_Id(Integer borrowerId);

    List<BookLoan> findByBook_Id(Integer bookId);

    List<BookLoan> findByReturnedFalse();

    @Query("SELECT bl FROM BookLoan bl WHERE bl.returned = false AND bl.dueDate < :today")
    List<BookLoan> findOverdue(@Param("today") LocalDate today);

    List<BookLoan> findByLoanDateBetween(LocalDate start, LocalDate end);

    @Modifying
    @Transactional
    @Query("UPDATE BookLoan bl SET bl.returned = true WHERE bl.id = :loanId")
    int markReturned(@Param("loanId") Integer loanId);
}

