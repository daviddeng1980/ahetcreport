package com.etc.daily.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LoginVO {
    private String token;
    private String tokenType;
    private Long expiresIn;
    private UserInfoVO userInfo;

    @Data
    public static class UserInfoVO {
        private Long id;
        private String username;
        private String realName;
        private String avatar;
        private List<String> roles;
        private List<MenuVO> menus;
        private List<String> permissions;
    }
}
