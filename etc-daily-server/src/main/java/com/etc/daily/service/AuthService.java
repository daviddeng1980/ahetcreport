package com.etc.daily.service;

import com.etc.daily.dto.LoginDTO;
import com.etc.daily.dto.UserDTO;
import com.etc.daily.vo.LoginVO;
import com.etc.daily.vo.UserVO;

import java.util.List;

public interface AuthService {
    LoginVO login(LoginDTO loginDTO);
    LoginVO refreshToken(String token);
    void logout(String token);
    UserVO getCurrentUser(Long userId);
}
