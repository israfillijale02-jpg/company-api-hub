package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.AuthResponse;
import com.jale.company_api_hub.dto.LoginRequest;
import com.jale.company_api_hub.dto.RegisterCompanyRequest;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.service.AuthService;
import com.jale.company_api_hub.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @PostMapping("/register-company")
    public void register(@RequestBody RegisterCompanyRequest request){
         authService.register(request);
    }


    @PostMapping("/verify")
    public void verify(@RequestParam String token){
        authService.verify(token);
    }


    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails user = (UserDetails) authentication.getPrincipal();


        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        AdminUser adminUser = (AdminUser) user;

        if (!adminUser.isEmailVerified()){
            throw new RuntimeException("Email not verified");
        }

        return new AuthResponse(accessToken, refreshToken);
    }


    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody String refreshToken) {

        String username = jwtService.extractUsername(refreshToken);

        UserDetails user = userDetailsService.loadUserByUsername(username);

        String newAccessToken = jwtService.generateAccessToken(user);

        return new AuthResponse(newAccessToken, refreshToken);
    }
}
