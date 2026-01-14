package se.lexicon.sprinlibraryapp;

import se.lexicon.sprinlibraryapp.entity.AppUser;
import se.lexicon.sprinlibraryapp.Repository.AppUserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AppCommandLineRunner implements CommandLineRunner {

    private final AppUserRepository appUserRepository;

    public AppCommandLineRunner(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public void run(String... args) {
        AppUser user = new AppUser();
        user.setUsername("Zhanti");
        user.setRegDate(LocalDateTime.now());

        appUserRepository.save(user);

        System.out.println(appUserRepository.findByUsername("Zhanti"));
    }
}
