package com.jale.company_api_hub.controller;

import com.jale.company_api_hub.dto.AdminResponse;
import com.jale.company_api_hub.dto.CreateAdminRequest;
import com.jale.company_api_hub.service.AdminService;
import com.jale.company_api_hub.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admins")
public class AdminController {

    private final AdminService adminService;
    private final JwtService jwtService;


    @PostMapping("/create")
    public void createAdmin(@RequestBody CreateAdminRequest request,
                            @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer companyId = jwtService.extractCredentials(token).getCompanyId();
        adminService.createAdmin(request, companyId);
    }

    @GetMapping("/{id}")
    public AdminResponse getAdminById(@PathVariable Long id,
                                      @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer companyId = jwtService.extractCredentials(token).getCompanyId();

        return adminService.getAdminByIdAndCompanyId(id, companyId);
    }

    @DeleteMapping("/{id}")
    public void deleteAdminById(@PathVariable Long id,
                                @RequestHeader(value = "Authorization") String authorization){
        String token = authorization.substring(7);
        Integer companyId = jwtService.extractCredentials(token).getCompanyId();

        adminService.deleteAdminByIdAndCompanyId(id, companyId);
    }

}
