package com.jale.company_api_hub.service;

import com.jale.company_api_hub.model.Company;
import com.jale.company_api_hub.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.PrettyPrinter;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyService {

    private final CompanyRepository companyRepository;


    public Optional<Company> findCompanyByApiKey(String apiKey){
        return companyRepository.findByApiKey(apiKey);
    }
}
