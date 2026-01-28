package com.springboot.learn.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.springboot.learn.model.User;
import com.springboot.learn.repo.UserRepo;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("DataInitializer running...");
        try {
            // Create admin user
            if (userRepo.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setPassword(passwordEncoder.encode("password"));
                adminUser.setRole("ADMIN");
                userRepo.save(adminUser);
                System.out.println("Default admin user created successfully");
            }
            
            // Create regular user
            if (userRepo.findByUsername("user").isEmpty()) {
                User regularUser = new User();
                regularUser.setUsername("user");
                regularUser.setPassword(passwordEncoder.encode("password"));
                regularUser.setRole("USER");
                userRepo.save(regularUser);
                System.out.println("Default regular user created successfully");
            }
        } catch (Exception e) {
            System.out.println("Error creating default users: " + e.getMessage());
            e.printStackTrace();
        }
    }
}