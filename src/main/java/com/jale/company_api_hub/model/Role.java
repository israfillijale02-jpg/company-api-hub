package com.jale.company_api_hub.model;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {

    SUPER_ADMIN,
    ADMIN;

    @Override
    public String getAuthority() {
        return this.name();
    }
}
