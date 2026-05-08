package com.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.service.UserService;

@SpringBootApplication
@MapperScan("com.example.mapper")
public class GraduateManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraduateManagementApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(UserService userService, PasswordEncoder passwordEncoder) {
        return args -> {
            userService.list().forEach(user -> {
                if (!passwordEncoder.matches("123456", user.getPassword())) {
                    String hash = passwordEncoder.encode("123456");
                    user.setPassword(hash);
                    userService.updateById(user);
                    System.out.println("DEBUG: Initialized/Fixed password for user: [" + user.getUsername() + "]");
                }
            });
        };
    }
}
