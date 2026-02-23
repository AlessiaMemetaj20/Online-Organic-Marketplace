package com.marketplace.organicmarketplace.security;

import com.marketplace.organicmarketplace.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class DbUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DbUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var u = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.withUsername(u.getUsername())
                .password(u.getPasswordHash())
                .roles(u.getRole().replace("ROLE_", "")) // ROLE_USER -> USER, ROLE_ADMIN -> ADMIN
                .build();
    }
}