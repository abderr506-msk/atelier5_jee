package fr.atelier.absences.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/style.css", "/error").permitAll()
                .requestMatchers("/etudiants/nouveau", "/etudiants/*/modifier", "/etudiants/*/supprimer",
                                 "/absences/*/supprimer").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/etudiants", "/etudiants/**").hasRole("ADMIN")
                .anyRequest().hasAnyRole("ADMIN", "ENSEIGNANT"))
            .formLogin(login -> login.loginPage("/login").defaultSuccessUrl("/etudiants", true))
            .logout(logout -> logout.logoutSuccessUrl("/login?logout"))
            .build();
    }

    @Bean
    InMemoryUserDetailsManager users(
            @Value("${ADMIN_PASSWORD:admin123}") String adminPassword,
            @Value("${PROF_PASSWORD:prof123}") String profPassword) {
        var encoder = new BCryptPasswordEncoder();
        return new InMemoryUserDetailsManager(
            User.withUsername("admin").password(encoder.encode(adminPassword)).roles("ADMIN").build(),
            User.withUsername("prof").password(encoder.encode(profPassword)).roles("ENSEIGNANT").build()
        );
    }

    @Bean
    BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
