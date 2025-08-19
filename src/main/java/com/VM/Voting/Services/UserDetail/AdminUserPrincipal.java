package com.VM.Voting.Services.UserDetail;


import com.VM.Voting.Entities.AdminEn;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;

public class AdminUserPrincipal implements UserDetails {
    private Timestamp createdAt;
    private AdminEn adminEn;
    public AdminUserPrincipal(AdminEn adminEn){
        this.createdAt=adminEn.getCreatedAt();
        this.adminEn=adminEn;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(adminEn.getRole()));
    }

    @Override
    public String getPassword() {
        return adminEn.getPassword();
    }

    @Override
    public String getUsername() {
        return adminEn.getAdminName();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
    public Timestamp createdAt(){
        return createdAt;
    }
}
