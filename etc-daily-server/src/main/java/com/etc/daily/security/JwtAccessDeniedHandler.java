package com.etc.daily.security;

import com.etc.daily.common.ResultCode;
import com.etc.daily.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        log.warn("权限不足: {}", request.getRequestURI());
        ResponseUtil.writeError(response, HttpServletResponse.SC_FORBIDDEN, 
                ResultCode.FORBIDDEN.getMessage());
    }
}
