package com.example.userdemo.util;

import com.example.userdemo.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class UserNameGenerator {
    private final UserRepository userRepository;
    private final Random random;
    public UserNameGenerator(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.random = new Random();
    }

    public String generateFromEmail(String email) {
        // Extract base username from email (part before @)
        String baseUsername = email.split("@")[0];

        // Clean the username (remove dots, special chars)
        baseUsername = baseUsername.replaceAll("[^a-zA-Z0-9]", "");

        // If empty after cleaning, use default
        if (baseUsername.isEmpty()) {
            baseUsername = "user";
        }

        String username = baseUsername;

        // Keep trying until we find a unique username
        int attempts = 0;
        while (userRepository.existsByUsername(username)) {
            // Generate random 4-digit number
            int randomNum = random.nextInt(1000, 10000); // 1000 to 9999
            username = baseUsername + randomNum;

            // Safety: prevent infinite loop
            attempts++;
            if (attempts > 100) {
                // If somehow we can't find unique username after 100 tries,
                // add timestamp
                username = baseUsername + System.currentTimeMillis();
                break;
            }
        }

        return username;
    }
}
