package com.ss16.controller;

import com.ss16.security.UserPrincipal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    @GetMapping("/auth/public")
    public String publicEndpoint() {
        return "API công khai - không cần đăng nhập!";
    }

    @GetMapping("/user/me")
    public ResponseEntity<Map<String, Object>> getCurrentUserInfo() {
        // Lấy thông tin người dùng hiện tại từ SecurityContextHolder
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", userPrincipal.getId());
            userInfo.put("username", userPrincipal.getUsername());
            userInfo.put("fullName", userPrincipal.getFullName());
            userInfo.put("email", userPrincipal.getEmail());
            userInfo.put("role", userPrincipal.getRole());
            userInfo.put("enabled", userPrincipal.isEnabled());

            return ResponseEntity.ok(userInfo);
        }

        return ResponseEntity.status(401).body(Map.of("error", "Chưa đăng nhập"));
    }
}
