package com.crio.reantalVideo.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.crio.reantalVideo.DTO.LoginRequest;
import com.crio.reantalVideo.Model.User;
import com.crio.reantalVideo.Service.UserService;
import com.crio.reantalVideo.Security.JwtUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@Valid @RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequest req) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
            );

            // Safer: use UserDetails interface
            UserDetails principal = (UserDetails) auth.getPrincipal();
            String role = principal.getAuthorities()
                    .stream()
                    .findFirst()
                    .map(a -> a.getAuthority().replace("ROLE_", "")) // normalize
                    .orElse("CUSTOMER");

            var token = jwtUtil.generateToken(principal.getUsername(), role);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (AuthenticationException ex) {
            // return a clear 401 JSON response instead of stacktrace
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }
    }
}
