package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.AdminResponse;
import com.jale.company_api_hub.dto.CreateAdminRequest;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.model.Company;
import com.jale.company_api_hub.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admins")
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/create")
    public void createAdmin(@RequestBody CreateAdminRequest request){
        adminService.createAdmin(request);
    }

    @GetMapping("/{id}")
    public AdminResponse getAdminById(@PathVariable Long id,
                                      @RequestParam Long companyId){
        return adminService.getAdminByIdAndCompanyId(id, companyId);
    }

    @DeleteMapping("/{id}")
    public void deleteAdminById(@PathVariable Long id,
                                @RequestParam Long companyId){
        adminService.deleteAdminByIdAndCompanyId(id, companyId);
    }
}
