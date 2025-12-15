package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.dtos.responses.JwtViewDTO;
import com.SEG3502.UYP_PMS.application.usecases.UpdatePassword;
import com.SEG3502.UYP_PMS.infrastructure.security.JwtService;
import com.SEG3502.UYP_PMS.infrastructure.security.UserDetailsExtended;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final DaoAuthenticationProvider authProvider;
    private final JwtService jwtService;
    private final UpdatePassword updatePassword;

    public AuthenticationController(DaoAuthenticationProvider authProvider, JwtService jwtService, UpdatePassword updatePassword) {
        this.authProvider = authProvider;
        this.jwtService = jwtService;
        this.updatePassword = updatePassword;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        try {
            Authentication authentication = authProvider.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            UserDetailsExtended user = (UserDetailsExtended) authentication.getPrincipal();

            if (user.isMustChangePassword()) {
                return ResponseEntity.ok(new JwtViewDTO(null, null, true));
            }

            String token = jwtService.generateToken(user);

            String role = user.getAuthorities()
                    .stream()
                    .findFirst()
                    .map(authority -> authority.getAuthority())
                    .orElse("NO_ROLE");

            return ResponseEntity.ok(new JwtViewDTO(token, role, false));

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }

    @PostMapping("/changepasswordlogin")
    public ResponseEntity<?> changePasswordLogin(
            @RequestParam String username,
            @RequestParam String oldpassword,
            @RequestParam String newpassword)
    {
        try {

            Authentication authentication = authProvider.authenticate(
                    new UsernamePasswordAuthenticationToken(username, oldpassword)
            );

            UserDetailsExtended user = (UserDetailsExtended) authentication.getPrincipal();

            if (!user.isMustChangePassword()) {
                return ResponseEntity.badRequest().body("Password already changed");
            }

            this.updatePassword.updatePassword(
                    username,
                    newpassword
            );
            
            String token = jwtService.generateToken(user);

            String role = user.getAuthorities()
                    .stream()
                    .findFirst()
                    .map(authority -> authority.getAuthority())
                    .orElse("NO_ROLE");

            return ResponseEntity.ok(new JwtViewDTO(token, role, false));

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }
}
