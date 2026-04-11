package com.klu.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.klu.controller.AuthController;

@Configuration
public class SecurityConfig {

    private final AuthController authController;

    SecurityConfig(AuthController authController) {
        this.authController = authController;
    }
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new  BCryptPasswordEncoder();
  }
  
  public InMemoryUserDetailsManager userDetails(PasswordEncoder encoder) {
    UserDetails admin = User.builder()
      .username("admin")
      .password(encoder.encode("admin123"))
      .roles("ADMIN")
      .build();
    UserDetails user = User.builder()
        .username("user")
        .password(encoder.encode("user123"))
        .roles("USER")
        .build();
    return new InMemoryUserDetailsManager(admin,user);
  }
  
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http)throws Exception {
    return http.csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(
        auth -> auth.requestMatchers("/").permitAll()
        .requestMatchers("/admin").hasRole("ADMIN")
        .requestMatchers("/user").hasAnyRole("USER","ADMIN")
        .anyRequest().authenticated()
        )
    .httpBasic(Customizer.withDefaults())
    .formLogin(Customizer.withDefaults())
    .build();
  }
}