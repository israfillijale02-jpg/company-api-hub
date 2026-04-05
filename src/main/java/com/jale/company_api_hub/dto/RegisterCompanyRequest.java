package com.jale.company_api_hub.dto;

import lombok.Data;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCompanyRequest {

    private String companyName;
    private String companyEmail;
    private String superAdminName;
    private String superAdminEmail;
    private String password;


}
