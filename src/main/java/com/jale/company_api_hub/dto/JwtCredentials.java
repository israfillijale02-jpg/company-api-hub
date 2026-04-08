package com.jale.company_api_hub.dto;

import com.jale.company_api_hub.model.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtCredentials {

    private String id;
    private String sub;
    private String role;
    private Integer companyId;
    private Integer userId;
}





