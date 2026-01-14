package se.lexicon.sprinlibraryapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.sprinlibraryapp.entity.AppUser;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Integer> {

    Optional<AppUser> findByUsername(String username);

    List<AppUser> findByRegDateBetween(LocalDateTime start, LocalDateTime end);

    Optional<AppUser> findByDetails_Id(Integer detailsId);

    Optional<AppUser> findByDetails_EmailIgnoreCase(String email);
}
