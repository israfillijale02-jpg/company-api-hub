package com.jale.company_api_hub.service;

import com.jale.company_api_hub.dto.AdminResponse;
import com.jale.company_api_hub.dto.CreateAdminRequest;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.model.Company;
import com.jale.company_api_hub.model.Role;
import com.jale.company_api_hub.model.UserStatus;
import com.jale.company_api_hub.repository.AdminUserRepository;
import com.jale.company_api_hub.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;


@RequiredArgsConstructor
@Service
public class AdminService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyRepository companyRepository;

    public void createAdmin(CreateAdminRequest request, Integer companyId){

        if(adminUserRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("User is already exist");
        } else {

            Company company = companyRepository.getCompanyById(companyId);

            AdminUser adminUser = AdminUser.builder()
                    .firstName(request.getFirstName())
                    .lastName(request.getLastName())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(Role.ADMIN)
                    .status(UserStatus.ACTIVE)
                    .emailVerified(true)
                    .company(company)
                    .createdAt(LocalDateTime.now())
                    .build();
            adminUserRepository.save(adminUser);
        }
    }

    public AdminResponse getAdminByIdAndCompanyId(Long id, Integer companyId){
        AdminUser adminUser = adminUserRepository.getAdminByIdAndCompanyId(id, companyId).orElseThrow();
        return mapToResponse(adminUser);
    }

    public void deleteAdminByIdAndCompanyId(Long id, Integer companyId){
        adminUserRepository.deleteAdminByIdAndCompanyId(id, companyId);
    }

    private AdminResponse mapToResponse(AdminUser admin) {
        return AdminResponse.builder()
                .id(admin.getId())
                .firstName(admin.getFirstName())
                .lastName(admin.getLastName())
                .email(admin.getEmail())
                .role(admin.getRole())
                .companyId(admin.getCompany().getId())
                .build();
    }

}
