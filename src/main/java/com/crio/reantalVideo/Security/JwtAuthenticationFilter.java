package com.crio.reantalVideo.Security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        final String header = request.getHeader("Authorization");
        log.debug("Incoming request {} {} - Authorization header: {}", request.getMethod(), request.getRequestURI(),
                header == null ? "null" : (header.length() > 64 ? header.substring(0, 64) + "..." : header));

        String token = null;
        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            token = header.substring(7).trim();
            log.debug("Token extracted (len={})", token.length());
        }

        if (token != null) {
            try {
                boolean valid = jwtUtil.validateToken(token);
                log.debug("JWT validation result: {}", valid);
                if (valid) {
                    String username = jwtUtil.extractUsername(token);
                    log.debug("JWT valid for username: {}", username);

                    var userDetails = userDetailsService.loadUserByUsername(username);
                    var authToken = new UsernamePasswordAuthenticationToken(userDetails, null,
                            userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    log.debug("SecurityContext set for user: {}", username);
                }
            } catch (Exception ex) {
                // Log the reason but DO NOT rethrow — let request continue (login endpoint must be reachable).
                log.debug("JWT processing failed: {}", ex.toString());
            }
        } else {
            log.debug("No Bearer token found in request");
        }

        chain.doFilter(request, response);
    }
}
