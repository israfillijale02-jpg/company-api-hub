package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.CreateProjectRequest;
import com.jale.company_api_hub.dto.ProjectResponse;
import com.jale.company_api_hub.service.JwtService;
import com.jale.company_api_hub.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final JwtService jwtService;


    @PostMapping("/create")
    public void createProject(@RequestBody CreateProjectRequest request,
                              @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer userId = jwtService.extractCredentials(token).getUserId();

         projectService.create(request, userId);
    }

    @GetMapping("/{id}")
    public ProjectResponse getProjectById(@PathVariable Long id,
                                          @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer companyId = jwtService.extractCredentials(token).getCompanyId();

        return projectService.getProjectByIdAndCompanyId(id, companyId);
    }

    @DeleteMapping("/{id}")
    public void deleteProjectById(@PathVariable Long id,
                                  @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer companyId = jwtService.extractCredentials(token).getCompanyId();

        projectService.deleteProjectByIdAndCompanyId(id, companyId);
    }
}
