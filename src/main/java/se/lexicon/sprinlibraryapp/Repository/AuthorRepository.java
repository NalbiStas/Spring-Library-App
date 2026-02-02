package se.lexicon.sprinlibraryapp.Repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import se.lexicon.sprinlibraryapp.entity.Author;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> {

    List<Author> findByFirstNameIgnoreCase(String firstName);

    List<Author> findByLastNameIgnoreCase(String lastName);

    List<Author> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String first, String last);

    List<Author> findByBooks_Id(Integer bookId);

    @Modifying
    @Transactional
    @Query("UPDATE Author a SET a.firstName = :firstName, a.lastName = :lastName WHERE a.authorId = :id")
    int updateNameById(@Param("id") Integer id,
                       @Param("firstName") String firstName,
                       @Param("lastName") String lastName);
}
