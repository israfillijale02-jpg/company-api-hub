package com.jale.company_api_hub.repository;

import com.jale.company_api_hub.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company getCompanyById(Long companyId);

    Optional<Company> findByApiKey(String apiKey);


}
