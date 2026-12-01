//CustomUserDetailsService is a service class that tells Spring Security how to find a user in your database.
package com.helpdesk.backend.security;

import org.springframework.security.core.userdetails.UserDetails;//Stores user authentication information.
import org.springframework.security.core.userdetails.UserDetailsService;//	Interface used to load user details.
import org.springframework.security.core.userdetails.UsernameNotFoundException;//Exception thrown when a user is not found.
import org.springframework.stereotype.Service;//Marks this class as a Spring service component.

import com.helpdesk.backend.entity.User;
import com.helpdesk.backend.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException("User not found")
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
