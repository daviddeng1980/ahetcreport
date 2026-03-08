package com.etc.daily.security;

import com.etc.daily.common.ResultCode;
import com.etc.daily.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        log.warn("未授权访问: {}", request.getRequestURI());
        ResponseUtil.writeError(response, HttpServletResponse.SC_UNAUTHORIZED, 
                ResultCode.UNAUTHORIZED.getMessage());
    }
}
