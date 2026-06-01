package com.ss16.security;

import com.ss16.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

/**
 * Lớp cầu nối giữa Entity User (database) và Spring Security
 * Implement UserDetails để Spring Security có thể hiểu và xác thực
 */
public class UserPrincipal implements UserDetails {

    private static final long serialVersionUID = 1L;

    // Lưu toàn bộ đối tượng User để sau này có thể lấy thêm thông tin mở rộng
    private final User user;

    // Danh sách quyền hạn (đã được chuyển đổi từ role string)
    private final Collection<? extends GrantedAuthority> authorities;

    /**
     * Constructor - Nhận User từ database và chuyển đổi role thành authorities
     * @param user Entity User từ database
     */
    public UserPrincipal(User user) {
        this.user = user;
        // Chuyển đổi role string thành GrantedAuthority object
        // Spring Security yêu cầu role phải có prefix "ROLE_"
        String roleName = user.getRole().startsWith("ROLE_")
                ? user.getRole()
                : "ROLE_" + user.getRole();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority(roleName));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        // Tài khoản không bao giờ hết hạn (có thể tùy chỉnh theo logic business)
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Tài khoản không bị khóa (có thể tùy chỉnh theo logic business)
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // Mật khẩu không hết hạn (có thể tùy chỉnh theo logic business)
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.isEnabled();
    }

    // ========== CÁC PHƯƠNG THỨC MỞ RỘNG ==========
    // Nhờ có các phương thức này, sau khi xác thực thành công,
    // chúng ta có thể lấy thêm thông tin user từ SecurityContextHolder

    public Long getId() {
        return user.getId();
    }

    public String getFullName() {
        return user.getFullName();
    }

    public String getEmail() {
        return user.getEmail();
    }

    public String getRole() {
        return user.getRole();
    }

    public User getUser() {
        return user;
    }
}