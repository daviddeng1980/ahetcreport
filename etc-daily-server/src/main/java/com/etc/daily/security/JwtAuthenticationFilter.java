package com.etc.daily.security;

import com.etc.daily.common.ResultCode;
import com.etc.daily.utils.JwtUtil;
import com.etc.daily.utils.ResponseUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(jwtUtil.getHeader());

        if (!StringUtils.hasText(authHeader) || !authHeader.startsWith(jwtUtil.getTokenPrefix() + " ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = jwtUtil.extractToken(authHeader);

        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            if (jwtUtil.isTokenExpired(token)) {
                ResponseUtil.writeError(response, HttpServletResponse.SC_UNAUTHORIZED, 
                        ResultCode.TOKEN_EXPIRED.getMessage());
                return;
            }

            jwtUtil.verifyToken(token);
            Long userId = jwtUtil.getUserIdFromToken(token);
            String username = jwtUtil.getUsernameFromToken(token);

            if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                UsernamePasswordAuthenticationToken authentication = 
                    new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            log.error("JWT验证失败", e);
            ResponseUtil.writeError(response, HttpServletResponse.SC_UNAUTHORIZED, 
                    ResultCode.TOKEN_INVALID.getMessage());
            return;
        }

        filterChain.doFilter(request, response);
    }
}
