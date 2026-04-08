package com.jale.company_api_hub.dto;

import com.jale.company_api_hub.model.Company;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProjectResponse {

    private Long id;
    private String name;
    private String description;
    private String callbackUrl;
    private String status;
    private Long adminId;
}
