package se.lexicon.sprinlibraryapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class BookLoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate loanDate;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Column(nullable = false)
    private boolean returned;

    @ManyToOne(optional = false)
    @JoinColumn(name = "borrower_id")
    private AppUser borrower;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id")
    private Book book;

    public BookLoan() {}

    public BookLoan(LocalDate loanDate, LocalDate dueDate, AppUser borrower, Book book) {
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.borrower = borrower;
        this.book = book;
        this.returned = false;
    }

    public Integer getId() { return id; }

    public LocalDate getLoanDate() { return loanDate; }
    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public AppUser getBorrower() { return borrower; }
    public void setBorrower(AppUser borrower) { this.borrower = borrower; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}
