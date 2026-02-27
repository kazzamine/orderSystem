package org.sm.springtutoadvanced.domain;

public enum Role {

    ROLE_USER,
    ROLE_ADMIN;

    public String getAuthority() {
        return name();
    }
}