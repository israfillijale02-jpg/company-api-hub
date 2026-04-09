package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.AdminResponse;
import com.jale.company_api_hub.dto.CreateAdminRequest;
import com.jale.company_api_hub.model.Company;
import com.jale.company_api_hub.service.AdminService;
import com.jale.company_api_hub.service.ApiKeyService;
import com.jale.company_api_hub.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admins")
public class AdminController {

    private final AdminService adminService;


    @PostMapping("/create")
    public void createAdmin(@RequestBody CreateAdminRequest request,
                            @RequestAttribute(value = "company") Company company){

        adminService.createAdmin(request, company.getId());
    }

    @GetMapping("/{id}")
    public AdminResponse getAdminById(@PathVariable Long id,
                                      @RequestAttribute(value = "company") Company company){

        return adminService.getAdminByIdAndCompanyId(id, company.getId());
    }

    @DeleteMapping("/{id}")
    public void deleteAdminById(@PathVariable Long id,
                                @RequestAttribute(value = "company") Company company){

        adminService.deleteAdminByIdAndCompanyId(id, company.getId());
    }

}
