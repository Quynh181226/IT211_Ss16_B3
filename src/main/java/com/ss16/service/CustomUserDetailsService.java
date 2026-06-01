package com.ss16.service;

import com.ss16.entity.User;
import com.ss16.repository.UserRepository;
import com.ss16.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm user trong database theo username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Không tìm thấy người dùng với username: " + username));

        // 2. Đóng gói user vào UserPrincipal (cầu nối với Spring Security)
        // 3. Trả về UserPrincipal để Spring Security xử lý xác thực
        return new UserPrincipal(user);
    }
}