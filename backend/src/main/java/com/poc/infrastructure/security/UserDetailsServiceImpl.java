package com.poc.infrastructure.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * In-memory UserDetailsService for the POC.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private static final Map<String, UserDetails> USERS;
    static {
        BCryptPasswordEncoder enc = new BCryptPasswordEncoder();
        USERS = Map.of(
            "user", User.builder().username("user").password(enc.encode("password")).roles("USER").build(),
            "admin", User.builder().username("admin").password(enc.encode("admin")).roles("USER","ADMIN").build()
        );
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails u = USERS.get(username);
        if (u == null) throw new UsernameNotFoundException("User not found: " + username);
        return u;
    }
}
