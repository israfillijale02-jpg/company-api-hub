package com.jale.company_api_hub.service;
import com.jale.company_api_hub.dto.RegisterCompanyRequest;
import com.jale.company_api_hub.model.*;
import com.jale.company_api_hub.repository.AdminUserRepository;
import com.jale.company_api_hub.repository.CompanyRepository;
import com.jale.company_api_hub.repository.VerificationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class AuthService {


    private final CompanyRepository companyRepository;
    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final VerificationTokenRepository verificationTokenRepository;
    private final ApiKeyService apiKeyService;

    public void register(RegisterCompanyRequest request){
        Company company = Company.builder()
                .name(request.getCompanyName())
                .companyEmail(request.getCompanyEmail())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .apiKey(UUID.randomUUID().toString())
                .build();

        companyRepository.save(company);

        AdminUser adminUser = AdminUser.builder()
                .firstName(request.getSuperAdminName())
                .email(request.getSuperAdminEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.SUPER_ADMIN)
                .status(UserStatus.ACTIVE)
                .emailVerified(false)
                .createdAt(LocalDateTime.now())
                .company(company)
                .build();

        adminUserRepository.save(adminUser);

        String token = UUID.randomUUID().toString();

        VerificationToken verificationToken = VerificationToken.builder()
                .token(token)
                .adminUser(adminUser)
                .expiryDate(LocalDateTime.now().plusMinutes(5))
                .build();
        verificationTokenRepository.save(verificationToken);

        System.out.println("localhost:8081/api/v1/auth/verify?token=" + token);
    }

    public void verify(String token) {

        VerificationToken verificationToken = verificationTokenRepository.findByToken(token);

        if (verificationToken.getExpiryDate().isBefore(LocalDateTime.now())){
            throw new RuntimeException();
        }

        AdminUser user = verificationToken.getAdminUser();
        user.setEmailVerified(true);

        adminUserRepository.save(user);


    }

    public AdminUser authenticate(String email, String password) {

        AdminUser user = adminUserRepository.findByEmail(email).orElseThrow();
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        throw new RuntimeException("user not found");
    }



    public AdminUser findByEmail(String email) {
        return adminUserRepository.findByEmail(email).orElseThrow();
    }
}
