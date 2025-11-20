package com.example.publications;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DemoData {

    @Bean
    CommandLineRunner loadDemo(PublicationRepository pubRepo,
                               RoleRepository roleRepo,
                               AppUserRepository userRepo,
                               PasswordEncoder passwordEncoder) {
        return args -> {

            // демо-публикации
            if (pubRepo.count() == 0) {
                pubRepo.save(new Publication("Efficient Data Pipelines", "Journal of Systems", 2024));
                pubRepo.save(new Publication("Spring Boot Patterns", "Software Engineering Today", 2023));
            }

            // роли
            if (roleRepo.count() == 0) {
                Role adminRole = new Role("ROLE_ADMIN");
                Role userRole = new Role("ROLE_USER");
                roleRepo.save(adminRole);
                roleRepo.save(userRole);
            }

            // пользователи admin / user
            if (userRepo.count() == 0) {
                Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                        .orElseThrow(() -> new IllegalStateException("ROLE_ADMIN not found"));
                Role userRole = roleRepo.findByName("ROLE_USER")
                        .orElseThrow(() -> new IllegalStateException("ROLE_USER not found"));

                // ADMIN (также может иметь роль USER)
                AppUser admin = new AppUser();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin")); // логин/пароль: admin/admin
                admin.getRoles().add(adminRole);
                admin.getRoles().add(userRole);
                userRepo.save(admin);

                // обычный USER
                AppUser user = new AppUser();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user")); // user/user
                user.getRoles().add(userRole);
                userRepo.save(user);
            }
        };
    }
}
