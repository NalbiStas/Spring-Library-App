package se.lexicon.sprinlibraryapp.Repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import se.lexicon.sprinlibraryapp.entity.AppUser;
import se.lexicon.sprinlibraryapp.entity.Details;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertNotNull;



@DataJpaTest
class AppUserRepositoryTest {

    @Autowired
    AppUserRepository appUserRepository;

    @Test
    void save_should_assign_id() {
        AppUser user = new AppUser();
        user.setUsername("testuser");
        user.setRegDate(LocalDateTime.now());

        AppUser saved = appUserRepository.save(user);

        assertNotNull(saved.getId());
    }
}
