package com.jale.company_api_hub.dto;

import com.jale.company_api_hub.model.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String refreshToken;

}
