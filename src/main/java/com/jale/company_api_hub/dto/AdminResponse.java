package com.jale.company_api_hub.dto;

import com.jale.company_api_hub.model.Role;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AdminResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private boolean active;
    private boolean emailVerified;
    private Long companyId;
}
