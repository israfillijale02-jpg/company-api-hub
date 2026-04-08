package com.jale.company_api_hub.service;

import com.jale.company_api_hub.dto.CreateProjectRequest;
import com.jale.company_api_hub.dto.ProjectResponse;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.model.Project;
import com.jale.company_api_hub.repository.AdminUserRepository;
import com.jale.company_api_hub.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final AdminUserRepository adminUserRepository;

    public void create(CreateProjectRequest request, Integer userId){

        AdminUser admin = adminUserRepository.
                getAdminById(userId);

        Project project = Project.builder()
                .description(request.getDescription())
                .name(request.getName())
                .callbackUrl(request.getCallbackUrl())
                .requestsPerMinuteLimit(request.getRequestsPerMinuteLimit())
                .status("ACTIVE")
                .createdBy(admin)
                .createdAt(LocalDateTime.now())
                .company(admin.getCompany())
                .totalRequestCount(0L)
                .build();
        projectRepository.save(project);
    }

    public ProjectResponse getProjectByIdAndCompanyId(Long projectId, Integer companyId){
        Project project = projectRepository
                .findByIdAndCompanyId(projectId, companyId);
        return mapToResponse(project);
    }

    public void deleteProjectByIdAndCompanyId(Long projectId, Integer companyId){
        Project project = projectRepository
                .findByIdAndCompanyId(projectId, companyId);
        projectRepository.delete(project);
    }


    private ProjectResponse mapToResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .callbackUrl(project.getCallbackUrl())
                .status(project.getStatus())
                .adminId(project.getCreatedBy().getId())
                .build();
    }

}
