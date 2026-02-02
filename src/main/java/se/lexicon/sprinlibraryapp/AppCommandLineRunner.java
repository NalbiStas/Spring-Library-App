package se.lexicon.sprinlibraryapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.lexicon.sprinlibraryapp.Repository.*;
import se.lexicon.sprinlibraryapp.entity.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class AppCommandLineRunner implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final BookRepository bookRepository;
    private final BookLoanRepository bookLoanRepository;
    private final AuthorRepository authorRepository;

    public AppCommandLineRunner(AppUserRepository appUserRepository,
                                BookRepository bookRepository,
                                BookLoanRepository bookLoanRepository,
                                AuthorRepository authorRepository) {
        this.appUserRepository = appUserRepository;
        this.bookRepository = bookRepository;
        this.bookLoanRepository = bookLoanRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public void run(String... args) {


        Details details = new Details();
        details.setEmail("zhanti@mail.com");
        details.setName("Zhanti");

        AppUser user = new AppUser();
        user.setUsername("Zhanti");
        user.setRegDate(LocalDateTime.now());
        user.setDetails(details);

        user = appUserRepository.save(user);
        System.out.println("User saved: " + user.getUsername() + " (id=" + user.getId() + ")");


        Book iliad = new Book("ISBN-ILIAD-001", "The Iliad", 30);
        Book warAndPeace = new Book("ISBN-WP-001", "War and Peace", 45);
        Book hero = new Book("ISBN-HERO-001", "The Hero with a Thousand Faces", 21);

        iliad = bookRepository.save(iliad);
        warAndPeace = bookRepository.save(warAndPeace);
        hero = bookRepository.save(hero);

        System.out.println("\nBooks saved:");
        System.out.println("- " + iliad.getTitle() + " (id=" + iliad.getId() + ")");
        System.out.println("- " + warAndPeace.getTitle() + " (id=" + warAndPeace.getId() + ")");
        System.out.println("- " + hero.getTitle() + " (id=" + hero.getId() + ")");


        Author homer = new Author("Homer", "Unknown");
        Author leoTolstoy = new Author("Leo", "Tolstoy");
        Author josephCampbell = new Author("Joseph", "Campbell");

        homer = authorRepository.save(homer);
        leoTolstoy = authorRepository.save(leoTolstoy);
        josephCampbell = authorRepository.save(josephCampbell);

        iliad.addAuthor(homer);
        warAndPeace.addAuthor(leoTolstoy);
        hero.addAuthor(josephCampbell);

        bookRepository.save(iliad);
        bookRepository.save(warAndPeace);
        bookRepository.save(hero);

        System.out.println("\nAuthors connected to books.");

        System.out.println("\nAuthors for each book:");
        System.out.println(iliad.getTitle() + ":");
        authorRepository.findByBooks_Id(iliad.getId())
                .forEach(a -> System.out.println("- " + a.getFirstName() + " " + a.getLastName()));

        System.out.println(warAndPeace.getTitle() + ":");
        authorRepository.findByBooks_Id(warAndPeace.getId())
                .forEach(a -> System.out.println("- " + a.getFirstName() + " " + a.getLastName()));

        System.out.println(hero.getTitle() + ":");
        authorRepository.findByBooks_Id(hero.getId())
                .forEach(a -> System.out.println("- " + a.getFirstName() + " " + a.getLastName()));


        System.out.println("\nBefore lending, Iliad available? " + iliad.isAvailable());

        BookLoan loan = user.lendBook(iliad);

        loan = bookLoanRepository.save(loan);
        bookRepository.save(iliad);
        appUserRepository.save(user);

        System.out.println("Loan created (id=" + loan.getId() + ")");
        System.out.println("Loan date: " + loan.getLoanDate());
        System.out.println("Due date:  " + loan.getDueDate());
        System.out.println("Returned?  " + loan.isReturned());
        System.out.println("After lending, Iliad available? " + iliad.isAvailable());


        System.out.println("\nActive loans (returned=false):");
        bookLoanRepository.findByReturnedFalse()
                .forEach(l -> System.out.println("- loanId=" + l.getId() + ", due=" + l.getDueDate()));

        System.out.println("\nOverdue loans (today=" + LocalDate.now() + "):");
        bookLoanRepository.findOverdue(LocalDate.now())
                .forEach(l -> System.out.println("- loanId=" + l.getId() + ", due=" + l.getDueDate()));


        user.returnLoan(loan);

        bookLoanRepository.save(loan);
        bookRepository.save(iliad);

        System.out.println("\nReturned the loan.");
        System.out.println("Returned? " + loan.isReturned());
        System.out.println("After return, Iliad available? " + iliad.isAvailable());

        System.out.println("\nActive loans after return:");
        bookLoanRepository.findByReturnedFalse()
                .forEach(l -> System.out.println("- loanId=" + l.getId()));
    }
}


