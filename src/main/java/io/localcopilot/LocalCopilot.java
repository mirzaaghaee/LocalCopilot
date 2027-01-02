package io.localcopilot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class LocalCopilot {
    public static void main(String[] args) {
        SpringApplication.run(LocalCopilot.class, args);
    }

    @Bean
    SecurityFilterChain closedUntilConfigured(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth.anyRequest().denyAll()).build();
    }
}
