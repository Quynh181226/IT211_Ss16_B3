package com.ss16.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Tắt CSRF (cho REST API)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Cấu hình phân quyền
                .authorizeHttpRequests(authorize -> authorize
                        // API công khai - không cần xác thực
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        // Tất cả các request khác đều yêu cầu xác thực
                        .anyRequest().authenticated()
                )
                // 3. Bật HTTP Basic Authentication
                .httpBasic(httpBasic -> {});

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Tạo tài khoản Alice
        UserDetails alice = User.builder()
                .username("alice")
                .password(passwordEncoder().encode("password123"))
                .roles("USER")
                .build();

        // Tạo tài khoản Bob
        UserDetails bob = User.builder()
                .username("bob")
                .password(passwordEncoder().encode("password456"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(alice, bob);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Sử dụng BCrypt để mã hóa mật khẩu
        return new BCryptPasswordEncoder(10);
    }
}