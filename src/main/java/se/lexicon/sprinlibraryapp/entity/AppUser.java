package se.lexicon.sprinlibraryapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private LocalDateTime regDate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "details_id")
    private Details details;

    @OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BookLoan> loans = new ArrayList<>();

    public AppUser() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getRegDate() {
        return regDate;
    }

    public void setRegDate(LocalDateTime regDate) {
        this.regDate = regDate;
    }

    public Details getDetails() {
        return details;
    }

    public void setDetails(Details details) {
        this.details = details;
        if (details != null) {
            details.setAppUser(this);
        }
    }

    public List<BookLoan> getLoans() {
        return loans;
    }

    public void addLoan(BookLoan loan) {
        if (loan == null) return;
        loans.add(loan);
        loan.setBorrower(this);
    }

    public void removeLoan(BookLoan loan) {
        if (loan == null) return;
        loans.remove(loan);
        loan.setBorrower(null);
    }

    // ---------- OPTIONAL PART 5 ----------
    public BookLoan lendBook(Book book) {
        if (book == null)
            throw new IllegalArgumentException("Book cannot be null");

        if (!book.isAvailable())
            throw new IllegalStateException("Book is not available");

        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(book.getMaxLoanDays());

        BookLoan loan = new BookLoan(loanDate, dueDate, this, book);

        book.setAvailable(false);
        addLoan(loan);

        return loan;
    }

    public void returnLoan(BookLoan loan) {
        if (loan == null) return;

        loan.setReturned(true);

        if (loan.getBook() != null) {
            loan.getBook().setAvailable(true);
        }
    }
}


