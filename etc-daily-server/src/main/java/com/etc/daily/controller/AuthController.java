package com.etc.daily.controller;

import com.etc.daily.common.Result;
import com.etc.daily.dto.LoginDTO;
import com.etc.daily.service.AuthService;
import com.etc.daily.utils.JwtUtil;
import com.etc.daily.vo.LoginVO;
import com.etc.daily.vo.UserVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO loginDTO) {
        return Result.success(authService.login(loginDTO));
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        String token = jwtUtil.extractToken(request.getHeader(jwtUtil.getHeader()));
        if (token != null) {
            authService.logout(token);
        }
        return Result.success();
    }

    @PostMapping("/refresh")
    public Result<LoginVO> refresh(HttpServletRequest request) {
        String token = jwtUtil.extractToken(request.getHeader(jwtUtil.getHeader()));
        return Result.success(authService.refreshToken(token));
    }

    @GetMapping("/info")
    public Result<UserVO> getCurrentUser(HttpServletRequest request) {
        String token = jwtUtil.extractToken(request.getHeader(jwtUtil.getHeader()));
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(authService.getCurrentUser(userId));
    }
}
