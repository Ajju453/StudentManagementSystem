package com.LearningPath.Learning.Path.Config;

import com.LearningPath.Learning.Path.Entity.User;
import com.LearningPath.Learning.Path.Entity.Enum.Role;
import com.LearningPath.Learning.Path.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        
        if(userRepository.findByEmail("abdeore45@gmail.com").isEmpty()) {
            User admin = new User();
            admin.setUsername("Super Admin");
            admin.setEmail("abdeore45@gmail.com");
            admin.setPassword(passwordEncoder.encode("abd018")); 
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            System.out.println("Default Admin created: abdeore45@gmail.com / abd018");
        } else {
            System.out.println("⚡ Admin already exists, skipping creation.");
        }
    }
}
