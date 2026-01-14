package se.lexicon.sprinlibraryapp.Repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import se.lexicon.sprinlibraryapp.entity.Details;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class DetailsRepositoryTest {

    @Autowired
    DetailsRepository detailsRepository;

    @Test
    void save_should_assign_id() {
        Details details = new Details();
        details.setEmail("test@email.com");
        details.setName("Test");

        Details saved = detailsRepository.save(details);

        assertNotNull(saved.getId());
    }
}
