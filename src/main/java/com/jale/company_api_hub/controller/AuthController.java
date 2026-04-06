package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.AuthResponse;
import com.jale.company_api_hub.dto.LoginRequest;
import com.jale.company_api_hub.dto.RegisterCompanyRequest;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.service.AuthService;
import com.jale.company_api_hub.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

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

        AdminUser user = authService.authenticate(request.getEmail(), request.getPassword());

        return tokenResponse(user);
    }


    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody String refreshToken) {

        String email = jwtService.extractUsername(refreshToken);
        AdminUser user = authService.findByEmail(email);

        return tokenResponse(user);
    }





    private AuthResponse tokenResponse(AdminUser user){
        return AuthResponse.builder()
                .accessToken(jwtService.generateAccessToken(user))
                .refreshToken(jwtService.generateRefreshToken(user))
                .build();
    }
}
