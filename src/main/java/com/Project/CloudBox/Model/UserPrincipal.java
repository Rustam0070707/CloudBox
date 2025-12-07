package com.Project.CloudBox.Model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails {
    private Users user;
    public UserPrincipal(Users user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return  Collections.singleton(new SimpleGrantedAuthority("USER"));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Or implement your account expiration logic here
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Or implement your account lock logic here
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Or implement your credentials expiration logic here
    }

    @Override
    public boolean isEnabled() {
        return true; // Or implement your account enabled/disabled logic here
    }
}
