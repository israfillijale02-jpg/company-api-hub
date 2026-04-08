package com.jale.company_api_hub.repository;

import com.jale.company_api_hub.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Project findByIdAndCompanyId(Long id, Integer companyId);
}
