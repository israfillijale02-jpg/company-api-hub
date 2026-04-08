package com.jale.company_api_hub.repository;

import com.jale.company_api_hub.model.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

    Optional<AdminUser> findByEmail(String email);

    Optional<AdminUser> getAdminByIdAndCompanyId(Long id, Integer companyId);


    void deleteAdminByIdAndCompanyId(Long id, Integer companyId);

    AdminUser getAdminById(Integer adminId);
}
