package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.CreateProjectRequest;
import com.jale.company_api_hub.dto.ProjectResponse;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;


    @PostMapping("/create")
    public void createProject(@RequestBody CreateProjectRequest request) {
         projectService.create(request);
    }

    @GetMapping("/{id}")
    public ProjectResponse getProjectById(@PathVariable Long id,
                                          @RequestParam Long companyId){

        return projectService.getProjectByIdAndCompanyId(id, companyId);
    }

    @DeleteMapping("/{id}")
    public void deleteProjectById(@PathVariable Long id,
                                  @RequestParam Long companyId){

        projectService.deleteProjectByIdAndCompanyId(id, companyId);
    }
}
