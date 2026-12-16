
package com.hcl.hotel_booking_system.security;

import com.hcl.hotel_booking_system.entity.AppUser;
import com.hcl.hotel_booking_system.enums.Role;
import com.hcl.hotel_booking_system.repository.AppUserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Value("${app.admin.full-name:System Admin}")
    private String adminFullName;

    @Value("${app.frontdesk.email:}")
    private String frontDeskEmail;

    @Value("${app.frontdesk.password:}")
    private String frontDeskPassword;

    @Value("${app.frontdesk.full-name:Front Desk Staff}")
    private String frontDeskFullName;

    public AdminUserInitializer(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createUser(
                adminEmail,
                adminPassword,
                adminFullName,
                Role.ADMIN
        );

        createUser(
                frontDeskEmail,
                frontDeskPassword,
                frontDeskFullName,
                Role.FRONT_DESK
        );
    }

    private void createUser(
            String emailValue,
            String password,
            String fullName,
            Role role) {

        if (emailValue == null || emailValue.isBlank()
                || password == null || password.isBlank()) {

            System.out.println(
                    role + " initialization skipped: credentials not configured.");
            return;
        }

        String email = emailValue.trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            System.out.println(
                    role + " initialization skipped: email already exists.");
            return;
        }

        AppUser user = new AppUser();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        userRepository.save(user);

        System.out.println(
                "Initial " + role + " account created successfully.");
    }
}
