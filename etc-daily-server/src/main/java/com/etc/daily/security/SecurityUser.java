package com.etc.daily.security;

import com.etc.daily.entity.SysUser;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Data
public class SecurityUser {
    private Long userId;
    private String username;
    private String realName;

    public static SecurityUser getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof SysUser) {
            SysUser user = (SysUser) authentication.getPrincipal();
            SecurityUser securityUser = new SecurityUser();
            securityUser.setUserId(user.getId());
            securityUser.setUsername(user.getUsername());
            securityUser.setRealName(user.getRealName());
            return securityUser;
        }
        return null;
    }

    public static Long getCurrentUserId() {
        SecurityUser user = getCurrentUser();
        return user != null ? user.getUserId() : null;
    }

    public static String getCurrentUsername() {
        SecurityUser user = getCurrentUser();
        return user != null ? user.getUsername() : null;
    }
}
