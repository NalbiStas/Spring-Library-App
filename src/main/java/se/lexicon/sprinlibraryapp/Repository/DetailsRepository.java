package se.lexicon.sprinlibraryapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.sprinlibraryapp.entity.Details;

import java.util.List;
import java.util.Optional;

public interface DetailsRepository extends JpaRepository<Details, Integer> {

    Optional<Details> findByEmail(String email);

    List<Details> findByNameContaining(String name);

    List<Details> findByNameIgnoreCase(String name);
}
