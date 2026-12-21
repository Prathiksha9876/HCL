package com.hcl.securityday;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }
 @Bean UserDetailsService users(PasswordEncoder encoder){
  return new InMemoryUserDetailsManager(
   User.withUsername("admin").password(encoder.encode("Admin@123")).roles("ADMIN").build(),
   User.withUsername("student").password(encoder.encode("Student@123")).roles("STUDENT").build());
 }
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
  return http.csrf(csrf->csrf.disable())
   .authorizeHttpRequests(auth->auth
    .requestMatchers("/api/health").permitAll()
    .requestMatchers("/api/admin/**").hasRole("ADMIN")
    .requestMatchers("/api/student/**").hasRole("STUDENT")
    .anyRequest().authenticated())
   .httpBasic(Customizer.withDefaults()).build();
 }
}
