package com.jale.company_api_hub.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateProjectRequest {

    private String name;
    private String description;
    private String callbackUrl;
    private Integer requestsPerMinuteLimit;
    private Long adminId;
}
