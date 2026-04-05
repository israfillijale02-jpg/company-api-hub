package com.jale.company_api_hub.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAdminRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Long companyId;
}
