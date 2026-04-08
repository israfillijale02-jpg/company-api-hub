package com.jale.company_api_hub.repository;

import com.jale.company_api_hub.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company getCompanyById(Integer companyId);


//    Optional<AdminUser> findByEmail (String email);
}
