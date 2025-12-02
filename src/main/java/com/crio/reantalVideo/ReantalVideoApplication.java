package com.crio.reantalVideo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.crio.reantalVideo.Model.User;
import com.crio.reantalVideo.Repository.UserRepository;

@SpringBootApplication
public class ReantalVideoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReantalVideoApplication.class, args);
    }

    // Seed an admin user on startup
    @Bean
    CommandLineRunner seed(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("admin@rental.com").isEmpty()) {
                User admin = new User();
                admin.setEmail("admin@rental.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setFirstName("Sanket");
                admin.setLastName("Verma");
                admin.setRole(User.Role.ADMIN);
                userRepository.save(admin);
            }
        };
    }
}
